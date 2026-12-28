
package com.rspc.controller;

import com.rspc.ChatRequest;
import com.rspc.ChatResponse;
import com.rspc.service.ChatService;

import org.springframework.web.bind.annotation.*;

@RestController
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/ai/chat")
    public String chat(@RequestParam String question) {
        return chatService.getAnswer(question);
    }

    @PostMapping("/ai/chat")
    public ChatResponse chatPost(@RequestBody ChatRequest request) {

        String answer = chatService.getAnswer(request.getQuestion());

        return new ChatResponse(answer);
    }
}