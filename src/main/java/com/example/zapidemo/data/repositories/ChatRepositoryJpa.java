package com.example.zapidemo.data.repositories;

import com.example.zapidemo.domain.entities.Chat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * JPA Repository interface for Chat entity.
 * This is the Spring Data JPA interface that provides database access.
 */
@Repository
public interface ChatRepositoryJpa extends JpaRepository<Chat, String> {
    
    Optional<Chat> findByLid(String lid);
    
    Optional<Chat> findByPhone(String phone);
}
