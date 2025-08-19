package com.example.tileapp.service.impl;

import com.example.tileapp.service.AIService;
import org.springframework.ai.chat.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AIServiceImpl implements AIService {

    @Autowired
    private OpenAiChatClient openAiChatClient;

    @Override
    public String chat(String content) {
        Prompt prompt = new Prompt(content);
        ChatResponse response = openAiChatClient.call(prompt);
        return response.getResult().getOutput().getContent();
    }
}