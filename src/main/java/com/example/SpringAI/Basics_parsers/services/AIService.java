package com.example.SpringAI.Basics_parsers.services;

import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.stereotype.Service;
import org.springframework.ai.chat.client.ChatClient;

import java.util.List;

@Service
public class AIService {

    private final ChatClient chatClient;
    private final OpenAiChatModel chatModel;

    AIService(OpenAiChatModel chatModel){
        this.chatModel=chatModel;
        this.chatClient=ChatClient.builder(chatModel).build();
    }

    public String chat(String message){

        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    public String chatWithSystem(String systemMessage,String userMessage){
        return chatClient
                .prompt()
                .system(systemMessage)
                .user(userMessage)
                .call()
                .content();
    }

    public String chatDirect(String message){
        Prompt prompt= new Prompt(message);
        return chatModel.call(prompt).getResult().getOutput().getContent();
    }
}
