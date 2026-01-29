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
public class SendVideoUseCase {

    private final ZApiHttpService zApiHttpService;

    public SendVideoUseCaseOutput execute(SendVideoUseCaseInput input) {
        try {
            Map<String, Object> requestBody = Map.of(
                "phone", input.getPhone(),
                "video", input.getVideo(),
                "caption", input.getCaption() != null ? input.getCaption() : ""
            );

            Map<String, Object> response = zApiHttpService.post("/send-video", requestBody);

            return SendVideoUseCaseOutput.builder()
                .success(true)
                .messageId(getMessageId(response))
                .build();
        } catch (Exception e) {
            log.error("Error sending video message", e);
            return SendVideoUseCaseOutput.builder()
                .success(false)
                .error(e.getMessage() != null ? e.getMessage() : "Failed to send video message")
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
    public static class SendVideoUseCaseInput {
        private String phone;
        private String video;
        private String caption;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SendVideoUseCaseOutput {
        private boolean success;
        private String messageId;
        private String error;
    }
}
