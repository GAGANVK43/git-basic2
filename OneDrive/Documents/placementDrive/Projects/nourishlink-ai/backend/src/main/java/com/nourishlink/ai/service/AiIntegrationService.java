package com.nourishlink.ai.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class AiIntegrationService {

    @Value("${ai-service.url:http://localhost:8000}")
    private String aiServiceUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public AiIntegrationService() {}

    @SuppressWarnings("unchecked")
    public Map<String, Object> predictFreshness(Map<String, Object> request) {
        String url = aiServiceUrl + "/predict/freshness";
        return restTemplate.postForObject(url, request, Map.class);
    }

    public Object recommendNgo(Map<String, Object> request) {
        String url = aiServiceUrl + "/recommend/ngo";
        return restTemplate.postForObject(url, request, Object.class);
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> calculateCarbon(Map<String, Object> request) {
        String url = aiServiceUrl + "/calculate/carbon";
        return restTemplate.postForObject(url, request, Map.class);
    }
}
