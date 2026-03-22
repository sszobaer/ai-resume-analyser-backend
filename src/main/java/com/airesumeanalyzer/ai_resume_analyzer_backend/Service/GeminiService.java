package com.airesumeanalyzer.ai_resume_analyzer_backend.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public Map<String, Object> analyzeResumeVsJob(String resumeText, String jobText) {

        String prompt = """
        You are an expert technical recruiter and ATS system.

        Evaluate the resume against the job description.

        SCORING RULES:
        - Technical skills: 40%%
        - Projects/experience: 30%%
        - Education: 15%%
        - Practices & problem solving: 10%%
        - Clarity: 5%%

        Respond ONLY with valid JSON:
        {
          "score": number,
          "summary": "3–5 line explanation"
        }

        Resume:
        %s

        Job Description:
        %s
        """.formatted(
                resumeText.substring(0, Math.min(resumeText.length(), 3500)),
                jobText
        );

        Map<String, Object> text = Map.of("text", prompt);
        Map<String, Object> part = Map.of("parts", List.of(text));
        Map<String, Object> body = Map.of("contents", List.of(part));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        String url = apiUrl + "?key=" + apiKey;

        ResponseEntity<String> response =
                restTemplate.postForEntity(url, entity, String.class);

        try {
            JsonNode root = objectMapper.readTree(response.getBody());

            // 1️⃣ Extract the text field safely
            String textResponse =
                    root.path("candidates")
                            .get(0)
                            .path("content")
                            .path("parts")
                            .get(0)
                            .path("text")
                            .asText();

            // 2️⃣ Clean the text (remove code blocks, extra quotes)
            textResponse = textResponse.trim()
                    .replaceAll("(?s)^```json", "")
                    .replaceAll("(?s)```$", "")
                    .replaceAll("\\\\n", "\n");

            // 3️⃣ Parse JSON into Map
            return objectMapper.readValue(textResponse, Map.class);

        } catch (Exception e) {
            System.err.println("Raw Gemini response: " + response.getBody());
            throw new RuntimeException("Failed to parse Gemini response", e);
        }
    }
}
