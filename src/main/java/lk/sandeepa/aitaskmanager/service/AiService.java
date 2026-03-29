package lk.sandeepa.aitaskmanager.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

@Service
public class AiService {

    private final WebClient webClient;
    private final String provider;

    public AiService(@Value("${ai.provider}") String provider,
                     @Value("${ai.openai.api.key}") String openaiKey,
                     @Value("${ai.openai.api.url}") String openaiUrl,
                     @Value("${ai.openrouter.api.key}") String openrouterKey,
                     @Value("${ai.openrouter.api.url}") String openrouterUrl,
                     ObjectMapper objectMapper) {   // ObjectMapper is auto-provided by Spring

        this.provider = provider.toLowerCase();

        String key = "openai".equals(this.provider) ? openaiKey : openrouterKey;
        String url = "openai".equals(this.provider) ? openaiUrl : openrouterUrl;

        this.webClient = WebClient.builder()
                .baseUrl(url)
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + key)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    public String getAiResponse(String userPrompt) {
        Map<String, Object> requestBody = Map.of(
                "model", "stepfun/step-3.5-flash:free",
                "messages", List.of(Map.of("role", "user", "content", userPrompt)),
                "max_tokens", 400,
                "temperature", 0.7
        );

        try {
            return webClient.post()
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

        } catch (WebClientResponseException e) {
            String errorBody = e.getResponseBodyAsString();
            System.err.println("=== AI API Error (" + provider.toUpperCase() + ") ===");
            System.err.println("Status: " + e.getStatusCode());
            System.err.println("Body: " + errorBody);
            throw new RuntimeException("AI API (" + provider + ") failed: " + errorBody, e);
        }
    }
}