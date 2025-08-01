package com.managing_users.repositories;

import com.managing_users.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    @Query("""
        SELECT u FROM User u WHERE u.username = :username
       """)
    Optional<User> findUserByUsername(String username);
}
