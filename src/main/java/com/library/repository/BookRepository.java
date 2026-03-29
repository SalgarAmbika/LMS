// File: src/main/java/com/library/repository/BookRepository.java

package com.library.repository;

import com.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/*
 * REPOSITORY INTERFACE
 *
 * By extending JpaRepository<Book, Long>, we get ALL these methods FOR FREE:
 *
 *   save(book)           → INSERT or UPDATE a book
 *   findAll()            → SELECT * FROM books
 *   findById(id)         → SELECT * FROM books WHERE id = ?
 *   deleteById(id)       → DELETE FROM books WHERE id = ?
 *   count()              → SELECT COUNT(*) FROM books
 *   existsById(id)       → Check if book exists
 *
 * JpaRepository<Book, Long>
 *   - Book = The entity this repository manages
 *   - Long = The data type of the primary key (id)
 *
 * @Repository tells Spring: "This is a database access class"
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /*
     * CUSTOM QUERY METHODS
     * Spring creates the SQL automatically based on method name!
     *
     * findByAuthor(author) → SELECT * FROM books WHERE author = ?
     * findByGenre(genre)   → SELECT * FROM books WHERE genre = ?
     * findByAvailable(true)→ SELECT * FROM books WHERE available = true
     *
     * This is called "Query Derivation" - Spring reads the method name
     * and creates the query for you!
     */
    List<Book> findByAuthor(String author);

    List<Book> findByGenre(String genre);

    List<Book> findByAvailable(boolean available);

    // Find books whose title contains a keyword (case-insensitive search)
    List<Book> findByTitleContainingIgnoreCase(String keyword);
}