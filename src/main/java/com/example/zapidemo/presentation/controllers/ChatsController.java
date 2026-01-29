package com.example.zapidemo.presentation.controllers;

import com.example.zapidemo.domain.entities.Chat;
import com.example.zapidemo.domain.usecases.chats.GetChatsUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/chats")
@RequiredArgsConstructor
public class ChatsController {

    private final GetChatsUseCase getChatsUseCase;

    @GetMapping("/get-chats")
    public ResponseEntity<List<Chat>> getChats() {
        List<Chat> chats = getChatsUseCase.execute();
        return ResponseEntity.ok(chats);
    }
}
