package com.example.SpringAI.controllers;

import com.example.SpringAI.services.AIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("api/chat")
public class AIController {


    private final AIService aiService;

    AIController(AIService aiService){
        this.aiService=aiService;
    }

    @PostMapping
    public ResponseEntity<?> chat(@RequestBody Map<String,String> request){
        try{
            String message=request.get("message");
            if(message==null || message.trim().isEmpty()){
                return new ResponseEntity<>(Map.of("error","Message is required"), HttpStatus.BAD_REQUEST);
            }

            String response= aiService.chat(message);
            return new ResponseEntity<>(Map.of("response",response),HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(Map.of("error","Failed to load request"+e), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/system")
    public ResponseEntity<?> chatWithSystem(@RequestBody Map<String,String> request){

        try{
            String systemMessage= request.get("system");
            String userMessage= request.get("message");
            if(userMessage==null || userMessage.trim().isEmpty()){
                return new ResponseEntity<>(Map.of("error","message is required"),HttpStatus.BAD_REQUEST);
            }

            String response=aiService.chatWithSystem(systemMessage,userMessage);
            return new ResponseEntity<>(Map.of("response",response),HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>("Server errror",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of(
                "status", "OpenRouter AI service is running",
                "provider", "OpenRouter",
                "free_models", "Available"
        ));
    }


}
