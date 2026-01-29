package com.example.zapidemo.domain.usecases.instance;

import com.example.zapidemo.data.services.ZApiHttpService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class DisconnectUseCase {

    private final ZApiHttpService zApiHttpService;

    public Map<String, Object> execute() {
        try {
            log.info("Disconnecting instance");
            return zApiHttpService.get("/disconnect");
        } catch (Exception e) {
            log.error("Error disconnecting instance", e);
            throw e;
        }
    }
}
