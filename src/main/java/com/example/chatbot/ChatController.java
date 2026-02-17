package com.example.chatbot;

import com.example.chatbot.model.ChatRequest;
import com.example.chatbot.model.ChatResponse;
import com.example.chatbot.service.ChatbotService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //This class handles HTTP requests, So whatever your method returns → automatically converted to JSON.
@RequestMapping("/chat") //This sets the base URL path for all endpoints in this class.
public class ChatController {
    public final ChatbotService chatbotService; //This controller depends on ChatbotService.

    //constructor
    public ChatController(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }
    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request){
        String reply = chatbotService.getReply(request.getMessage());
       // return new ChatResponse(reply);
        return new ChatResponse("APP_VERSION_DEBUG_123");

    }

    @GetMapping("/history")
    public List<ConversationEntity> getHistory() {
        return chatbotService.getAllConversations();
    }


}
