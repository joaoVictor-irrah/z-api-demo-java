package com.example.zapidemo.data.repositories;

import com.example.zapidemo.domain.entities.Chat;
import com.example.zapidemo.domain.repositories.ChatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ChatRepositoryImpl implements ChatRepository {
    
    private final ChatRepositoryJpa chatRepositoryJpa;
    
    @Override
    public List<Chat> findAll() {
        return chatRepositoryJpa.findAll();
    }
    
    @Override
    public Optional<Chat> findById(String id) {
        return chatRepositoryJpa.findById(id);
    }
    
    @Override
    public Optional<Chat> findByLid(String lid) {
        return chatRepositoryJpa.findByLid(lid);
    }
    
    @Override
    public Optional<Chat> findByPhone(String phone) {
        return chatRepositoryJpa.findByPhone(phone);
    }
    
    @Override
    public Chat save(Chat chat) {
        return chatRepositoryJpa.save(chat);
    }
    
    @Override
    public void deleteById(String id) {
        chatRepositoryJpa.deleteById(id);
    }
}
