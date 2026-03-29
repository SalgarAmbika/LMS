// File: src/main/java/com/library/entity/User.java

package com.library.entity;

import jakarta.persistence.*;

/*
 * USER ENTITY
 * Represents a library member/student who can borrow books
 *
 * Table structure:
 * | id | name          | email              | phone      |
 * |----|---------------|--------------------|------------|
 * | 1  | Rahul Sharma  | rahul@email.com    | 9876543210 |
 * | 2  | Priya Patel   | priya@email.com    | 9123456789 |
 */

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    // unique = true: No two users can have the same email
    private String email;

    @Column(nullable = false)
    private String phone;

    // ============ CONSTRUCTORS ============

    public User() {
    }

    public User(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // ============ GETTERS AND SETTERS ============

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}