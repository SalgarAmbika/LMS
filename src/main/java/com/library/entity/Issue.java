// File: src/main/java/com/library/entity/IssueRepository.java

package com.library.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

/*
 * ISSUE ENTITY
 * Records WHICH book was given to WHICH user and WHEN
 *
 * This is a RELATIONSHIP table - it connects Books and Users
 *
 * Table structure:
 * | id | book_id | user_id | issue_date | return_date | returned |
 * |----|---------|---------|------------|-------------|----------|
 * | 1  | 1       | 2       | 2024-01-15 | null        | false    |
 * | 2  | 3       | 1       | 2024-01-10 | 2024-01-20  | true     |
 */

@Entity
@Table(name = "issues")
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     * @ManyToOne = Many issues can belong to ONE book
     * Think: "One book can be issued multiple times (to different people,
     * at different times)"
     *
     * @JoinColumn = This creates a FOREIGN KEY column "book_id" in issues table
     * It's like saying: "This issue is LINKED to a specific book"
     */
    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    /*
     * @ManyToOne = Many issues can belong to ONE user
     * Think: "One user can borrow multiple books over time"
     */
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private LocalDate issueDate;

    private LocalDate returnDate;

    @Column(nullable = false)
    private boolean returned = false;  // Default: book not yet returned

    // ============ CONSTRUCTORS ============

    public Issue() {
    }

    public Issue(Book book, User user, LocalDate issueDate) {
        this.book = book;
        this.user = user;
        this.issueDate = issueDate;
        this.returned = false;
    }

    // ============ GETTERS AND SETTERS ============

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    @Override
    public String toString() {
        return "Issue{" +
                "id=" + id +
                ", book=" + book.getTitle() +
                ", user=" + user.getName() +
                ", issueDate=" + issueDate +
                ", returnDate=" + returnDate +
                ", returned=" + returned +
                '}';
    }
}