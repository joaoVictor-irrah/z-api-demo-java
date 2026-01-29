package com.example.zapidemo.presentation.controllers;

import com.example.zapidemo.domain.usecases.instance.DisconnectUseCase;
import com.example.zapidemo.domain.usecases.instance.GetMeUseCase;
import com.example.zapidemo.domain.usecases.instance.GetQrCodeUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/instance")
@RequiredArgsConstructor
public class InstanceController {

    private final GetQrCodeUseCase getQrCodeUseCase;
    private final DisconnectUseCase disconnectUseCase;
    private final GetMeUseCase getMeUseCase;

    @GetMapping("/qr-code")
    public ResponseEntity<GetQrCodeUseCase.GetQrCodeUseCaseOutput> getQrCode() {
        GetQrCodeUseCase.GetQrCodeUseCaseOutput output = getQrCodeUseCase.execute();
        return ResponseEntity.ok(output);
    }

    @GetMapping("/disconnect")
    public ResponseEntity<Map<String, Object>> disconnect() {
        Map<String, Object> result = disconnectUseCase.execute();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> getMe() {
        Map<String, Object> result = getMeUseCase.execute();
        return ResponseEntity.ok(result);
    }
}
