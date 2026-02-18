package com.example.E_learning_projectBackend.repository;

import com.example.E_learning_projectBackend.entity.User;
import com.example.E_learning_projectBackend.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    List<User> findByRole(Role role);

    Optional<User> findByIdAndRole(Long id, Role role);

    @Query("SELECT u FROM User u WHERE u.role = 'INSTRUCTOR' AND u.isVerified = true")
    List<User> findVerifiedInstructors();

    @Query("SELECT COUNT(u) FROM User u WHERE u.role = :role")
    Long countByRole(@Param("role") Role role);

    List<User> findByNameContainingIgnoreCase(String name);
}
