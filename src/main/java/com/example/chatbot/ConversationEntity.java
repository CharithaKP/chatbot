package com.example.chatbot;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity //without @Entity, it's just a java class --> With @Entity, it becomes: A database-managed object.
@Getter
@Setter
@NoArgsConstructor

public class ConversationEntity {
    @Id // means primary key of the table
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Let the database automatically generate this ID.
    private Long id;
    private String userMessage;
    private String botReply;
    private LocalDateTime createdAt;
}
