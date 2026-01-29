package com.example.zapidemo.domain.usecases.messages;

import com.example.zapidemo.data.services.ZApiHttpService;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class SendTextUseCase {

    private final ZApiHttpService zApiHttpService;

    public SendTextUseCaseOutput execute(SendTextUseCaseInput input) {
        try {
            Map<String, Object> requestBody = Map.of(
                "phone", input.getPhone(),
                "message", input.getMessage()
            );

            Map<String, Object> response = zApiHttpService.post("/send-text", requestBody);

            return SendTextUseCaseOutput.builder()
                .success(true)
                .messageId(getMessageId(response))
                .build();
        } catch (Exception e) {
            log.error("Error sending text message", e);
            return SendTextUseCaseOutput.builder()
                .success(false)
                .error(e.getMessage() != null ? e.getMessage() : "Failed to send text message")
                .build();
        }
    }

    private String getMessageId(Map<String, Object> response) {
        if (response.containsKey("messageId")) {
            return response.get("messageId").toString();
        } else if (response.containsKey("id")) {
            return response.get("id").toString();
        }
        return null;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SendTextUseCaseInput {
        private String phone;
        private String message;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SendTextUseCaseOutput {
        private boolean success;
        private String messageId;
        private String error;
    }
}
