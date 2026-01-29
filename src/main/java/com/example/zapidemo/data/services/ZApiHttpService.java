package com.example.zapidemo.data.services;

import com.example.zapidemo.data.config.ZApiConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class ZApiHttpService {

    private final ZApiConfig zApiConfig;
    private final WebClient.Builder webClientBuilder;

    public Map<String, Object> get(String endpoint) {
        try {
            String url = zApiConfig.getBaseUrl() + endpoint;
            log.info("GET {}", url);

            return webClientBuilder.build()
                .get()
                .uri(url)
                .header("Client-Token", zApiConfig.getClientToken())
                .retrieve()
                .bodyToMono(Map.class)
                .block();
        } catch (Exception e) {
            log.error("Error on GET {}", endpoint, e);
            throw new RuntimeException("Failed to execute GET request: " + e.getMessage(), e);
        }
    }

    public Map<String, Object> post(String endpoint, Map<String, Object> data) {
        try {
            String url = zApiConfig.getBaseUrl() + endpoint;
            log.info("POST {}", url);

            return webClientBuilder.build()
                .post()
                .uri(url)
                .header("Client-Token", zApiConfig.getClientToken())
                .header("Content-Type", "application/json")
                .bodyValue(data)
                .retrieve()
                .bodyToMono(Map.class)
                .block();
        } catch (Exception e) {
            log.error("Error on POST {}", endpoint, e);
            throw new RuntimeException("Failed to execute POST request: " + e.getMessage(), e);
        }
    }

    public List<Map<String, Object>> getList(String endpoint) {
        try {
            String url = zApiConfig.getBaseUrl() + endpoint;
            log.info("GET (List) {}", url);

            return webClientBuilder.build()
                .get()
                .uri(url)
                .header("Client-Token", zApiConfig.getClientToken())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<Map<String, Object>>>() {})
                .block();
        } catch (Exception e) {
            log.error("Error on GET (List) {}", endpoint, e);
            throw new RuntimeException("Failed to execute GET (List) request: " + e.getMessage(), e);
        }
    }
}
