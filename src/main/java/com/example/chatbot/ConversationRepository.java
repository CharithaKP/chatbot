package com.example.chatbot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/* What it means
This tells Spring:
“This class handles database operations.”
It marks this as a data access layer component.

What Spring does internally:
Registers this as a Bean
Adds exception translation
Makes it injectable (@Autowired)

Why do we need it?
Because we want separation:
Controller → Service → Repository → Database
*/

@Repository
public interface ConversationRepository extends JpaRepository<ConversationEntity, Long> { }
