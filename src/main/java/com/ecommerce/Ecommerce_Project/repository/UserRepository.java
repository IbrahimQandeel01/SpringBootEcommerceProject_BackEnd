package com.ecommerce.Ecommerce_Project.repository;

import com.ecommerce.Ecommerce_Project.model.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUserName(String username);

    boolean existsByUserName(@Size(min = 3, max = 20) String username);

    boolean existsByEmail(@NotBlank @Email String email);
}
