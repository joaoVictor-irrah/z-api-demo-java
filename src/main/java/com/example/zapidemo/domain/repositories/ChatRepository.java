package com.example.zapidemo.domain.repositories;

import com.example.zapidemo.domain.entities.Chat;

import java.util.List;
import java.util.Optional;

public interface ChatRepository {
    
    List<Chat> findAll();
    
    Optional<Chat> findById(String id);
    
    Optional<Chat> findByLid(String lid);
    
    Optional<Chat> findByPhone(String phone);
    
    Chat save(Chat chat);
    
    void deleteById(String id);
}
