// File: src/main/java/com/library/entity/BookRepository.java

package com.library.entity;

import jakarta.persistence.*;

/*
 * ENTITY CLASS = DATABASE TABLE
 *
 * Think of it like this:
 * - The class "Book" = a TABLE called "books" in the database
 * - Each field (id, title, author) = a COLUMN in that table
 * - Each Book object you create = a ROW in that table
 *
 * Example:
 * | id | title              | author         | isbn          | available |
 * |----|--------------------|----------------|---------------|-----------|
 * | 1  | Java Programming   | James Gosling  | 978-0134685    | true      |
 * | 2  | Spring Boot Guide  | Rod Johnson    | 978-1234567    | false     |
 */

@Entity                    // Tells Spring: "This class is a database table"
@Table(name = "books")     // The table name in database will be "books"
public class Book {

    @Id                    // This field is the PRIMARY KEY (unique identifier)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // AUTO-INCREMENT: Database automatically assigns 1, 2, 3, 4...
    // You don't need to set the ID manually
    private Long id;

    /*
     * @Column customizes the column properties
     * nullable = false means this field CANNOT be empty
     * Think: "Every book MUST have a title"
     */
    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(unique = true)  // No two books can have the same ISBN
    private String isbn;

    @Column(nullable = false)
    private String genre;

    /*
     * 'available' tracks if the book can be borrowed
     * true = book is on the shelf, can be borrowed
     * false = someone already borrowed it
     */
    @Column(nullable = false)
    private boolean available = true;  // Default: book is available

    // ============ CONSTRUCTORS ============

    /*
     * DEFAULT CONSTRUCTOR (No arguments)
     * JPA REQUIRES this. Without it, Spring cannot create Book objects
     * from database rows.
     */
    public Book() {
    }

    /*
     * PARAMETERIZED CONSTRUCTOR
     * Used when WE want to create a Book object with values
     */
    public Book(String title, String author, String isbn, String genre) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.genre = genre;
        this.available = true;
    }

    // ============ GETTERS AND SETTERS ============
    /*
     * WHY do we need these?
     * - Fields are "private" (no one can access directly)
     * - Getters: Allow READING the value
     * - Setters: Allow CHANGING the value
     *
     * It's like a bank locker:
     * - You can't just open it (private)
     * - You need a key (getter/setter) to access it
     */

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // ============ toString ============
    // Useful for printing/debugging
    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", genre='" + genre + '\'' +
                ", available=" + available +
                '}';
    }
}