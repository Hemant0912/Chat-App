package com.hemant.projects.chat_app.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        config.enableSimpleBroker("/topic");
        // 👉 server will send messages to clients using /topic
        // example: /topic/room/123

        config.setApplicationDestinationPrefixes("/app");
        // 👉 client sends messages to server using /app
        // example: /app/sendMessage/123
    }
    // ================= ENDPOINT =================
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/chat")
                // 👉 this is WebSocket connection URL
                .setAllowedOrigins("http://localhost:3000")
                // 👉 allow React frontend

                .withSockJS();
        // 👉 fallback if WebSocket not supported
    }


}
