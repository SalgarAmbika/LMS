// File: src/main/java/com/library/service/IssueService.java

package com.library.service;

import com.library.entity.Book;
import com.library.entity.Issue;
import com.library.entity.User;
import com.library.repository.IssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class IssueService {

    @Autowired
    private IssueRepository issueRepository;

    @Autowired
    private BookService bookService;

    @Autowired
    private UserService userService;

    /**
     * ISSUE a book to a user
     *
     * Business Rules:
     * 1. Book must exist
     * 2. User must exist  
     * 3. Book must be available (not already issued)
     */
    public Issue issueBook(Long bookId, Long userId) {
        // Step 1: Get the book (throws error if not found)
        Book book = bookService.getBookById(bookId);

        // Step 2: Get the user (throws error if not found)
        User user = userService.getUserById(userId);

        // Step 3: Check if book is available
        if (!book.isAvailable()) {
            throw new RuntimeException(
                    "Book '" + book.getTitle() + "' is already issued to someone else!"
            );
        }

        // Step 4: Create the issue record
        Issue issue = new Issue();
        issue.setBook(book);
        issue.setUser(user);
        issue.setIssueDate(LocalDate.now());  // Today's date
        issue.setReturned(false);

        // Step 5: Mark book as NOT available
        book.setAvailable(false);
        // We need to save the book's updated status
        bookService.updateBookAvailability(book);

        // Step 6: Save the issue record
        return issueRepository.save(issue);
    }

    /**
     * RETURN a book
     *
     * When a user returns a book:
     * 1. Find the active issue for that book
     * 2. Set return date to today
     * 3. Mark issue as returned
     * 4. Mark book as available again
     */
    public Issue returnBook(Long issueId) {
        // Step 1: Find the issue
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException(
                        "Issue record not found with id: " + issueId));

        // Step 2: Check if already returned
        if (issue.isReturned()) {
            throw new RuntimeException("This book has already been returned!");
        }

        // Step 3: Set return date and mark as returned
        issue.setReturnDate(LocalDate.now());
        issue.setReturned(true);

        // Step 4: Make the book available again
        Book book = issue.getBook();
        book.setAvailable(true);
        bookService.updateBookAvailability(book);

        // Step 5: Save updated issue
        return issueRepository.save(issue);
    }

    /**
     * Get all issues (history)
     */
    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }

    /**
     * Get all currently active issues (books not returned yet)
     */
    public List<Issue> getActiveIssues() {
        return issueRepository.findByReturnedFalse();
    }

    /**
     * Get issue history for a specific user
     */
    public List<Issue> getIssuesByUser(Long userId) {
        User user = userService.getUserById(userId);
        return issueRepository.findByUser(user);
    }
}