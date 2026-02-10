package com.example.SpringAI.OwndataTrainBasics;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/olympics")
public class OlympicController {

    private final ChatClient chatClient;

    @Value("classpath:/prompts/olympic.st")
    private Resource promptResource;
    @Value("classpath:/docs/olympicsports.txt")
    private Resource docsResource;

    private final OpenAiChatModel openAiChatModel;
    public OlympicController(OpenAiChatModel openAiChatModel) {
        this.openAiChatModel=openAiChatModel;
        this.chatClient=ChatClient.builder(openAiChatModel).build();
    }



    @PostMapping
    private List<OlympicPojo> chat(@RequestParam String message, @RequestParam boolean stuffit) throws IOException {


        String sports= docsResource.getContentAsString(Charset.defaultCharset());


        return chatClient.prompt()
                .user(u->{
                    u.text(promptResource);
                    u.param("question", message);
                    u.param("context", stuffit? sports:"" );
                }).call().entity(new ParameterizedTypeReference<List<OlympicPojo>>() {
                });
    }
}
