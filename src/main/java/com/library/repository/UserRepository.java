// File: src/main/java/com/library/repository/UserRepository.java

package com.library.repository;

import com.library.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /*
     * Optional<User> = "Maybe there's a user, maybe not"
     * It prevents NullPointerException
     *
     * Think: When you search for a user by email,
     * they might exist or might not. Optional handles both cases safely.
     */
    Optional<User> findByEmail(String email);

    // Check if email already exists (useful when adding new user)
    boolean existsByEmail(String email);
}