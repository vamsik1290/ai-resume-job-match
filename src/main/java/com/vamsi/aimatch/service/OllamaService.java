package com.vamsi.aimatch.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class OllamaService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${ollama.base-url:http://localhost:11434}")
    private String baseUrl;

    @Value("${ollama.model:llama3.1}")
    private String model;

    public String analyzeMatch(String resumeText, String jobDescription) {
        String prompt = """
                Compare the resume with the job description and provide:
                1. A match summary
                2. Missing skills
                3. Interview questions

                Resume:
                %s

                Job Description:
                %s
                """.formatted(resumeText, jobDescription);

        Map<String, Object> request = Map.of(
                "model", model,
                "prompt", prompt,
                "stream", false);

        Map<?, ?> response = restTemplate.postForObject(
                baseUrl + "/api/generate", request, Map.class);

        if (response == null || response.get("response") == null) {
            return "";
        }
        return response.get("response").toString();
    }
}
