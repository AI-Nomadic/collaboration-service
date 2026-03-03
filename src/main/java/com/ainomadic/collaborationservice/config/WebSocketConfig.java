package com.ainomadic.collaborationservice.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(@SuppressWarnings("null") MessageBrokerRegistry config) {
        // Prefix for server-to-client broadcasts (The "Topic")
        // Clients subscribe to: /topic/trip/{tripId}
        config.enableSimpleBroker("/topic");

        // Prefix for client-to-server messages (The "App")
        // Clients send to: /app/trip/{tripId}/update
        config.setApplicationDestinationPrefixes("/app");
    }

    @SuppressWarnings("null")
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // The WebSocket entry point
        registry.addEndpoint("/ws-collab")
                .setAllowedOriginPatterns("*"); // Handles CORS across all origins
    }
}
