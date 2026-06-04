package org.example.java_web_service_session18_bai1.repository;

import org.example.java_web_service_session18_bai1.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
