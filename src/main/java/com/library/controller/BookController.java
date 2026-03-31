// File: src/main/java/com/library/controller/BookController.java

package com.library.controller;

import com.library.entity.Book;
import com.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
 * @RestController = This class handles HTTP requests and returns JSON responses
 *
 * @RequestMapping("/api/books") = All URLs in this class start with /api/books
 *
 * @CrossOrigin = Allow React (running on port 3000) to call this API
 * Without this, browser blocks the request (CORS policy)
 */
@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "http://localhost:3000")
public class BookController {

    @Autowired
    private BookService bookService;

    /*
     * ============ CREATE ============
     *
     * POST http://localhost:8080/api/books
     *
     * @PostMapping = "When someone sends a POST request to /api/books, run this method"
     * @RequestBody = "Take the JSON from the request body and convert it to a Book object"
     *
     * Request Body (JSON):
     * {
     *   "title": "Java Programming",
     *   "author": "James Gosling",
     *   "isbn": "978-0134685991",
     *   "genre": "Technology"
     * }
     *
     * Response: The saved book with its auto-generated ID
     */
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        try {
            Book savedBook = bookService.addBook(book);
            // HttpStatus.CREATED = 201 (Resource created successfully)
            return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.BAD_REQUEST);
        }
    }

    /*
     * ============ READ ALL ============
     *
     * GET http://localhost:8080/api/books
     *
     * @GetMapping = "When someone sends a GET request to /api/books, run this method"
     *
     * Response: List of all books as JSON array
     * [
     *   {"id": 1, "title": "Java Programming", ...},
     *   {"id": 2, "title": "Spring Boot Guide", ...}
     * ]
     */
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> books = bookService.getAllBooks();
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    /*
     * ============ READ ONE ============
     *
     * GET http://localhost:8080/api/books/1
     *
     * @PathVariable = Takes the {id} from the URL
     * Example: /api/books/5 → id = 5
     */
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        try {
            Book book = bookService.getBookById(id);
            return new ResponseEntity<>(book, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.NOT_FOUND);
        }
    }

    /*
     * ============ SEARCH ============
     *
     * GET http://localhost:8080/api/books/search?keyword=java
     *
     * @RequestParam = Takes the query parameter from URL
     * Example: /api/books/search?keyword=java → keyword = "java"
     */
    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchBooks(@RequestParam String keyword) {
        List<Book> books = bookService.searchBooks(keyword);
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    /*
     * ============ GET AVAILABLE BOOKS ============
     *
     * GET http://localhost:8080/api/books/available
     */
    @GetMapping("/available")
    public ResponseEntity<List<Book>> getAvailableBooks() {
        List<Book> books = bookService.getAvailableBooks();
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    /*
     * ============ UPDATE ============
     *
     * PUT http://localhost:8080/api/books/1
     *
     * Request Body (JSON):
     * {
     *   "title": "Advanced Java",
     *   "author": "James Gosling",
     *   "isbn": "978-0134685991",
     *   "genre": "Technology"
     * }
     */
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id,
                                           @RequestBody Book book) {
        try {
            Book updatedBook = bookService.updateBook(id, book);
            return new ResponseEntity<>(updatedBook, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.NOT_FOUND);
        }
    }

    /*
     * ============ DELETE ============
     *
     * DELETE http://localhost:8080/api/books/1
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id) {
        try {
            bookService.deleteBook(id);
            return new ResponseEntity<>("Book deleted successfully!", HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    /*
     * ============ COUNT ============
     *
     * GET http://localhost:8080/api/books/count
     */
    @GetMapping("/count")
    public ResponseEntity<Long> getBookCount() {
        return new ResponseEntity<>(bookService.getBookCount(), HttpStatus.OK);
    }
}