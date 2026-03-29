// File: src/main/java/com/library/LibraryManagementSystemApplication.java

package com.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * @SpringBootApplication = This is the STARTING POINT of our application
 *
 * Think of it like the "main gate" of a school.
 * Everything starts from here.
 *
 * This single annotation actually combines 3 things:
 * 1. @Configuration    - "This class has settings"
 * 2. @EnableAutoConfiguration - "Spring, please set things up automatically"
 * 3. @ComponentScan    - "Spring, scan all packages and find my classes"
 */
@SpringBootApplication
public class LibraryManagmentSystemApplication {

    public static void main(String[] args) {
        // This line STARTS the entire application
        SpringApplication.run(LibraryManagmentSystemApplication.class, args);
        System.out.println("=================================");
        System.out.println("Library Management System Started!");
        System.out.println("Backend:    http://localhost:8080");
        System.out.println("H2 Console: http://localhost:8080/h2-console");
        System.out.println("=================================");
    }
}