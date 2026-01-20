package com.sajid.ollama_ai;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class Controller {
    public final OllamaService ollamaService;

    public Controller(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }

    @GetMapping("/ai/{prompt}")
    public ResponseEntity<?> ai(@PathVariable("prompt") String prompt) {
        String content = ollamaService.chat(prompt);

        return ResponseEntity.ok().body(content);
    }

    @GetMapping("/ai/topic")
    public ResponseEntity<?> ai(@RequestBody PromptTemplate promptTemplate) {
        String content = ollamaService.topicChat(promptTemplate);
        return ResponseEntity.ok().body(content);
    }
    @GetMapping("/assistant/{prompt}")
    public ResponseEntity<?> assistant(@PathVariable("prompt") String prompt) {
        String content = ollamaService.assistantChat(prompt);

        return ResponseEntity.ok().body(content);
    }
}
