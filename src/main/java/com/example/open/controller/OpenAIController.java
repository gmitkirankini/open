package com.example.open.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/api")
public class OpenAIController {

    private final ChatClient chatClient;

    public OpenAIController(ChatClient.Builder chatClient){
        this.chatClient = chatClient.build();
    }

    @GetMapping("/chat")
    public String openAIChatMethod(@RequestParam("prompt") String prompt){
        return chatClient.prompt(prompt).call().content();
    }

}
