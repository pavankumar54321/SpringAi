package com.example.boostconfident.Controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OllamaController {

  //  private final ChatModel chatModel;

   /* public OllamaController(ChatModel chatModel){
        this.chatModel = chatModel;
    }*/
    private ChatClient chatClient;
    public OllamaController(ChatClient.Builder builder, ChatMemory chatMemory){
        this.chatClient=builder
               // .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
    }
    @GetMapping("/api/{message}")
    public String ans(@PathVariable String message){
      /*  return chatClient
                .prompt(message)
                .call()
                .content(); */
        ChatResponse chatResponse=chatClient
                .prompt()
                .call()
                .chatResponse();
        System.out.println(chatResponse.getMetadata().getModel());
        String response=chatResponse
                .getResult()
                .getOutput()
                .getText();
        return response
    }
    @GetMapping("/api/home")
    public String home(){
        return "alexa here";
    }
}
