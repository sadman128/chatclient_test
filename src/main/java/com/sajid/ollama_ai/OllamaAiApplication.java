package com.sajid.ollama_ai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OllamaAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(OllamaAiApplication.class, args);
    }

}


/*
Practical Task:
Task 1:
Create a Spring Boot application using Spring AI that:
*. Accepts a user prompt via REST API
*. Sends the prompt to an AI model (Anyone)
*. Returns the generated response

Task 2:
Create a prompt template that:
*. Accepts username and topic
*. Generates a personalized response using Spring AI

Task 3:
Build a simple AI assistant service that:*. Receives a question
*. Generates an answer using Spring AI
*. Logs prompt for future model training anonymously and response to the user
 */