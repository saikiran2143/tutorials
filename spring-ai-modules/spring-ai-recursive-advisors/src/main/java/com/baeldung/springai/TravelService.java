package com.baeldung.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.stereotype.Service;

@Service
public class TravelService {

    private final ChatClient chatClient;

    // Der ChatClient.Builder wird automatisch von Spring Boot bereitgestellt
    public TravelService(ChatClient.Builder builder) {
        this.chatClient = builder
                // Wir fügen einen Standard-Advisor hinzu, der die Ein-/Ausgaben loggt
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .build();
    }

    public String getTravelTip(String destination) {
        return this.chatClient
                .prompt()
                .user("Gib mir drei Geheimtipps für eine Reise nach: " + destination)
                .call()
                .content();
    }
}