package com.example.zapidemo.presentation.controllers;

import com.example.zapidemo.domain.usecases.messages.SendImageUseCase;
import com.example.zapidemo.domain.usecases.messages.SendTextUseCase;
import com.example.zapidemo.domain.usecases.messages.SendVideoUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/messages")
@RequiredArgsConstructor
public class MessagesController {

    private final SendTextUseCase sendTextUseCase;
    private final SendImageUseCase sendImageUseCase;
    private final SendVideoUseCase sendVideoUseCase;

    @PostMapping("/send-text")
    public ResponseEntity<SendTextUseCase.SendTextUseCaseOutput> sendText(
        @RequestBody SendTextUseCase.SendTextUseCaseInput input) {
        SendTextUseCase.SendTextUseCaseOutput output = sendTextUseCase.execute(input);
        return ResponseEntity.ok(output);
    }

    @PostMapping("/send-image")
    public ResponseEntity<SendImageUseCase.SendImageUseCaseOutput> sendImage(
        @RequestBody SendImageUseCase.SendImageUseCaseInput input) {
        SendImageUseCase.SendImageUseCaseOutput output = sendImageUseCase.execute(input);
        return ResponseEntity.ok(output);
    }

    @PostMapping("/send-video")
    public ResponseEntity<SendVideoUseCase.SendVideoUseCaseOutput> sendVideo(
        @RequestBody SendVideoUseCase.SendVideoUseCaseInput input) {
        SendVideoUseCase.SendVideoUseCaseOutput output = sendVideoUseCase.execute(input);
        return ResponseEntity.ok(output);
    }
}
