// File: src/main/java/com/library/controller/IssueController.java

package com.library.controller;

import com.library.entity.Issue;
import com.library.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issues")
@CrossOrigin(origins = "http://localhost:3000")
public class IssueController {

    @Autowired
    private IssueService issueService;

    /*
     * ISSUE A BOOK
     * POST http://localhost:8080/api/issues/issue?bookId=1&userId=2
     *
     * This takes bookId and userId as query parameters
     */
    @PostMapping("/issue")
    public ResponseEntity<Issue> issueBook(@RequestParam Long bookId,
                                           @RequestParam Long userId) {
        try {
            Issue issue = issueService.issueBook(bookId, userId);
            return new ResponseEntity<>(issue, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.BAD_REQUEST);
        }
    }

    /*
     * RETURN A BOOK
     * PUT http://localhost:8080/api/issues/return/1
     *
     * Takes the issue ID and marks it as returned
     */
    @PutMapping("/return/{issueId}")
    public ResponseEntity<Issue> returnBook(@PathVariable Long issueId) {
        try {
            Issue issue = issueService.returnBook(issueId);
            return new ResponseEntity<>(issue, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.BAD_REQUEST);
        }
    }

    // GET http://localhost:8080/api/issues
    @GetMapping
    public ResponseEntity<List<Issue>> getAllIssues() {
        List<Issue> issues = issueService.getAllIssues();
        return new ResponseEntity<>(issues, HttpStatus.OK);
    }

    // GET http://localhost:8080/api/issues/active
    @GetMapping("/active")
    public ResponseEntity<List<Issue>> getActiveIssues() {
        List<Issue> issues = issueService.getActiveIssues();
        return new ResponseEntity<>(issues, HttpStatus.OK);
    }

    // GET http://localhost:8080/api/issues/user/1
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Issue>> getIssuesByUser(@PathVariable Long userId) {
        try {
            List<Issue> issues = issueService.getIssuesByUser(userId);
            return new ResponseEntity<>(issues, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.NOT_FOUND);
        }
    }
}