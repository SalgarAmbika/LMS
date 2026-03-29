// File: src/main/java/com/library/service/BookService.java

package com.library.service;

import com.library.entity.Book;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/*
 * @Service tells Spring: "This class contains business logic"
 * Spring creates ONE object of this class and manages it (Singleton pattern)
 */
@Service
public class BookService {

    /*
     * @Autowired = "Spring, please INJECT the BookRepository here"
     *
     * Think of it like this:
     * - BookService is a Chef
     * - BookRepository is the Storage Room
     * - @Autowired = "Hey Spring, connect me to the storage room"
     *
     * Without @Autowired, bookRepository would be null and crash!
     */
    @Autowired
    private BookRepository bookRepository;

    // ============ CREATE ============

    /**
     * Add a new book to the library
     * @param book The book to add
     * @return The saved book (with auto-generated ID)
     */
    public Book addBook(Book book) {
        // Set available to true by default (new book is available)
        book.setAvailable(true);

        // save() does: INSERT INTO books (title, author, ...) VALUES (?, ?, ...)
        return bookRepository.save(book);
    }

    // ============ READ ============

    /**
     * Get ALL books in the library
     * @return List of all books
     */
    public List<Book> getAllBooks() {
        // findAll() does: SELECT * FROM books
        return bookRepository.findAll();
    }

    /**
     * Get a single book by its ID
     * @param id The book's ID
     * @return The book if found, otherwise throws exception
     */
    public Book getBookById(Long id) {
        /*
         * findById returns Optional<Book>
         * .orElseThrow() = "If book not found, throw an error"
         *
         * Think: You go to a library shelf looking for book #5
         * - If it's there → great, take it
         * - If not → "Sorry, book not found!"
         */
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    /**
     * Search books by title keyword
     */
    public List<Book> searchBooks(String keyword) {
        return bookRepository.findByTitleContainingIgnoreCase(keyword);
    }

    /**
     * Get all available books
     */
    public List<Book> getAvailableBooks() {
        return bookRepository.findByAvailable(true);
    }

    // ============ UPDATE ============

    /**
     * Update an existing book's details
     * @param id The ID of the book to update
     * @param updatedBook The new book details
     * @return The updated book
     */
    public Book updateBook(Long id, Book updatedBook) {
        // Step 1: Find the existing book
        Book existingBook = getBookById(id);

        // Step 2: Update ONLY the fields that are provided
        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setIsbn(updatedBook.getIsbn());
        existingBook.setGenre(updatedBook.getGenre());
        // Note: We don't update 'available' here - that's managed by issue/return

        // Step 3: Save the updated book
        // save() is smart: if ID exists, it does UPDATE instead of INSERT
        return bookRepository.save(existingBook);
    }

    // ============ DELETE ============

    /**
     * Delete a book from the library
     * @param id The ID of the book to delete
     */
    public void deleteBook(Long id) {
        // First check if book exists
        Book book = getBookById(id);

        // Check if book is currently issued
        if (!book.isAvailable()) {
            throw new RuntimeException(
                    "Cannot delete book '" + book.getTitle() +
                            "' - it is currently issued to someone. Return it first!"
            );
        }

        // deleteById() does: DELETE FROM books WHERE id = ?
        bookRepository.deleteById(id);
    }

    /**
     * Get total count of books
     */
    public long getBookCount() {
        return bookRepository.count();
    }
    /**
     * Update only the availability status of a book
     * Used internally by IssueService when issuing/returning books
     */
    public void updateBookAvailability(Book book) {
        bookRepository.save(book);
    }
}