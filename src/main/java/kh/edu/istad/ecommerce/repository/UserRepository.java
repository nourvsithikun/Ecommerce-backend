package kh.edu.istad.ecommerce.repository;

import kh.edu.istad.ecommerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    // Derived Query Method - DQM
    // SELECT EXISTS (SELECT 1 FROM users WHERE username = ?)
    boolean existsByUsername(String username);

    Optional<User> findByUsernameAndIsActiveTrue(String username);

    // Prefix
    List<User> findByFullNameStartsWithIgnoreCase(String fullName);

    // Infix
    List<User> findByFullNameContainsIgnoreCase(String fullName);
}