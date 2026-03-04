package com.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class DeepSeekClientServiceImpl implements DeepSeekClientService {

    private static final String OLLAMA_API_URL = "http://localhost:11434/api/generate";

    @Override
    public String getAnswer(String question) {
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // 构建Ollama API请求体
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "deepseek-r1:1.5b"); // Ollama模型名称
        requestBody.put("prompt", question);
        requestBody.put("stream", false); // 非流式响应
        requestBody.put("options", Map.of(
                "temperature", 0.7,
                "top_p", 0.8
        ));

        HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(requestBody, headers);

        try {
            // 发送请求到Ollama API
            ResponseEntity<Map> response = restTemplate.exchange(
                    OLLAMA_API_URL,
                    HttpMethod.POST,
                    requestEntity,
                    Map.class
            );

            // 处理Ollama响应
            if (response.getStatusCode() == HttpStatus.OK) {
                Map<String, Object> responseBody = response.getBody();
                if (responseBody != null && responseBody.containsKey("response")) {
                    return (String) responseBody.get("response");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "抱歉，AI回答生成失败 (本地模型调用错误)";
    }
}
