package com.example.zapidemo.domain.usecases.instance;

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
public class GetQrCodeUseCase {

    private final ZApiHttpService zApiHttpService;

    public GetQrCodeUseCaseOutput execute() {
        try {
            Map<String, Object> response = zApiHttpService.get("/qr-code/image");

            return GetQrCodeUseCaseOutput.builder()
                .value(response.get("value") != null ? response.get("value").toString() : null)
                .image(response.get("image") != null ? response.get("image").toString() : null)
                .status(response.get("status") != null ? response.get("status").toString() : "success")
                .build();
        } catch (Exception e) {
            log.error("Error getting QR Code", e);
            return GetQrCodeUseCaseOutput.builder()
                .status("error")
                .error(e.getMessage() != null ? e.getMessage() : "Failed to get QR Code")
                .build();
        }
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class GetQrCodeUseCaseOutput {
        private String value;
        private String image;
        private String status;
        private String error;
    }
}
