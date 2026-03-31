// File: src/main/java/com/library/config/DataLoader.java

package com.library.config;

import com.library.entity.Book;
import com.library.entity.User;
import com.library.repository.BookRepository;
import com.library.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {

        if (bookRepository.count() == 0) {

            System.out.println("Loading sample books...");

            Book b1 = new Book();
            b1.setTitle("Java: The Complete Reference");
            b1.setAuthor("Herbert Schildt");
            b1.setIsbn("978-1260440232");
            b1.setGenre("Technology");
            b1.setAvailable(true);
            bookRepository.save(b1);

            Book b2 = new Book();
            b2.setTitle("Clean Code");
            b2.setAuthor("Robert C. Martin");
            b2.setIsbn("978-0132350884");
            b2.setGenre("Technology");
            b2.setAvailable(true);
            bookRepository.save(b2);

            Book b3 = new Book();
            b3.setTitle("The Great Gatsby");
            b3.setAuthor("F. Scott Fitzgerald");
            b3.setIsbn("978-0743273565");
            b3.setGenre("Fiction");
            b3.setAvailable(true);
            bookRepository.save(b3);

            Book b4 = new Book();
            b4.setTitle("To Kill a Mockingbird");
            b4.setAuthor("Harper Lee");
            b4.setIsbn("978-0061120084");
            b4.setGenre("Fiction");
            b4.setAvailable(true);
            bookRepository.save(b4);

            Book b5 = new Book();
            b5.setTitle("Introduction to Algorithms");
            b5.setAuthor("Thomas H. Cormen");
            b5.setIsbn("978-0262033848");
            b5.setGenre("Technology");
            b5.setAvailable(true);
            bookRepository.save(b5);

            Book b6 = new Book();
            b6.setTitle("Head First Design Patterns");
            b6.setAuthor("Eric Freeman");
            b6.setIsbn("978-0596007126");
            b6.setGenre("Technology");
            b6.setAvailable(true);
            bookRepository.save(b6);

            System.out.println("Books loaded: " + bookRepository.count());
        }

        if (userRepository.count() == 0) {

            System.out.println("Loading sample users...");

            User u1 = new User();
            u1.setName("Rahul Sharma");
            u1.setEmail("rahul@email.com");
            u1.setPhone("9876543210");
            userRepository.save(u1);

            User u2 = new User();
            u2.setName("Priya Patel");
            u2.setEmail("priya@email.com");
            u2.setPhone("9123456789");
            userRepository.save(u2);

            User u3 = new User();
            u3.setName("Amit Kumar");
            u3.setEmail("amit@email.com");
            u3.setPhone("9988776655");
            userRepository.save(u3);

            User u4 = new User();
            u4.setName("Sneha Reddy");
            u4.setEmail("sneha@email.com");
            u4.setPhone("9112233445");
            userRepository.save(u4);

            System.out.println("Users loaded: " + userRepository.count());
        }

        System.out.println("=================================");
        System.out.println("Library Management System Started!");
        System.out.println("Books: " + bookRepository.count());
        System.out.println("Users: " + userRepository.count());
        System.out.println("Backend:    http://localhost:8080");
        System.out.println("H2 Console: http://localhost:8080/h2-console");
        System.out.println("=================================");
    }
}