package com.example.chatbot.service;

import com.example.chatbot.ConversationEntity;
import com.example.chatbot.ConversationRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ChatbotService {

    public String msgResponse(String userMessage){

        if(userMessage.contains("hello") || userMessage.contains("hi")){
            return "hello how can I help you";
        }
        if(userMessage.contains("help")) {
            return "help beka?";
        }
        if(userMessage.contains("bye")) {
            return "tata bye bye";
        }
        return "hmmm nange gothilla";
    }

    @Autowired
    private ConversationRepository repository;
    public String getReply(String userMessage){
        System.out.println("INSIDE UPDATED getReply METHOD");
        String reply = msgResponse(userMessage);
        ConversationEntity conversation = new ConversationEntity();
        conversation.setBotReply(reply);
        conversation.setCreatedAt(LocalDateTime.now());
        conversation.setUserMessage(userMessage);
        repository.saveAndFlush(conversation);
        return reply;
    }

    public List<ConversationEntity> getAllConversations() {
        return repository.findAll();
    }
}
