// File: src/main/java/com/library/repository/IssueRepository.java

package com.library.repository;

import com.library.entity.Issue;
import com.library.entity.Book;
import com.library.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Long> {

    // Find all books issued to a specific user
    List<Issue> findByUser(User user);

    // Find all issues for a specific book
    List<Issue> findByBook(Book book);

    // Find active issue (book issued but not returned yet)
    Optional<Issue> findByBookAndReturnedFalse(Book book);

    // Find all currently active issues (books not yet returned)
    List<Issue> findByReturnedFalse();

    // Find all returned issues
    List<Issue> findByReturnedTrue();
}