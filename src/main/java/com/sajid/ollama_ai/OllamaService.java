package com.sajid.ollama_ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

@Service
public class OllamaService {
    private final ChatClient chatClient;

    public OllamaService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String chat(String prompt) {
        return chatClient.prompt().user(prompt).call().content();
    }

    public String topicChat(PromptTemplate promptTemplate) {
        return chatClient.prompt().user("My username is " + promptTemplate.getUsername()
        + " and topic is '"+ promptTemplate.getTopic() + "'. write a personalised short note").call().content();
        // could be the lowest effort

    }

    public String assistantChat(String prompt) {
        String log = chatClient.prompt().user("Answer this question as an AI ASSISTANT. Question : " + prompt + " ?").call().content();

        try {
            synchronized (this) {
                Files.write(
                        Path.of("log.txt"),
                        prompt.getBytes(),
                        StandardOpenOption.CREATE,
                        StandardOpenOption.APPEND
                );
            }

        } catch (IOException e) {
            IO.println(e.getMessage());
            throw new RuntimeException(e);
        }

        return log;
    }

}
