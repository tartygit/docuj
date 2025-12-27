package com.example.ollamadoclingfaiss.service;

import org.springframework.ai.chat.StreamingChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Map;

@Service
public class OllamaService {

    private final StreamingChatClient chatClient;

    public OllamaService(StreamingChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public Flux<String> generateResponse(String query, String context) {
        String systemMessage = """
                You are a helpful assistant.
                Context: {context}
                User: {query}
                Task: Provide a natural, conversational answer that synthesizes the context, like ChatGPT.
                """;
        SystemPromptTemplate systemPromptTemplate = new SystemPromptTemplate(systemMessage);
        var systemMessagePrompt = systemPromptTemplate.createMessage(Map.of("context", context, "query", query));

        Prompt prompt = new Prompt(List.of(systemMessagePrompt));

        return chatClient.stream(prompt).map(chatResponse -> chatResponse.getResult().getOutput().getContent());
    }
}
