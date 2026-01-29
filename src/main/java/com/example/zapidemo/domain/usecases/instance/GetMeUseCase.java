package com.example.zapidemo.domain.usecases.instance;

import com.example.zapidemo.data.services.ZApiHttpService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class GetMeUseCase {

    private final ZApiHttpService zApiHttpService;

    public Map<String, Object> execute() {
        try {
            log.info("Getting device information");
            return zApiHttpService.get("/me");
        } catch (Exception e) {
            log.error("Error getting device information", e);
            throw e;
        }
    }
}
