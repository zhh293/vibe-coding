package com.example.tileapp.controller;

import com.example.tileapp.service.AIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/ai")
public class AIController {

    @Autowired
    private AIService aiService;

    @PostMapping("/chat")
    public ResponseEntity<?> chat(@RequestBody Map<String, String> request) {
        String content = request.get("content");
        if (content == null || content.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of(
                    "code", 400,
                    "msg", "Content cannot be empty"
            ));
        }

        String response = aiService.chat(content);

        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("msg", "AI chat successful");
        result.put("data", Map.of("response", response));

        return ResponseEntity.ok(result);
    }
}