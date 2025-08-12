package com.example.onlinegrocery.repository;

import com.example.onlinegrocery.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
