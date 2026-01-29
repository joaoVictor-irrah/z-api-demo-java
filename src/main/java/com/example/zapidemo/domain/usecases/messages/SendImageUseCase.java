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
public class SendImageUseCase {

    private final ZApiHttpService zApiHttpService;

    public SendImageUseCaseOutput execute(SendImageUseCaseInput input) {
        try {
            Map<String, Object> requestBody = Map.of(
                "phone", input.getPhone(),
                "image", input.getImage(),
                "caption", input.getCaption() != null ? input.getCaption() : ""
            );

            Map<String, Object> response = zApiHttpService.post("/send-image", requestBody);

            return SendImageUseCaseOutput.builder()
                .success(true)
                .messageId(getMessageId(response))
                .build();
        } catch (Exception e) {
            log.error("Error sending image message", e);
            return SendImageUseCaseOutput.builder()
                .success(false)
                .error(e.getMessage() != null ? e.getMessage() : "Failed to send image message")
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
    public static class SendImageUseCaseInput {
        private String phone;
        private String image;
        private String caption;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SendImageUseCaseOutput {
        private boolean success;
        private String messageId;
        private String error;
    }
}
