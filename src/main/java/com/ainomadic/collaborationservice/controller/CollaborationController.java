package com.ainomadic.collaborationservice.controller;

import com.ainomadic.collaborationservice.model.dto.ChatMessage;
import com.ainomadic.collaborationservice.model.dto.TripUpdateMessage;
import com.ainomadic.collaborationservice.service.ChatMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.Instant;
import java.util.List;

@Controller
@RequestMapping("/collab")
@RequiredArgsConstructor
public class CollaborationController {

    private final ChatMessageService chatMessageService;

    // ── Trip real-time updates ──────────────────────────────────────────────

    /**
     * Client sends to: /app/trip/{tripId}/update
     * Server broadcasts to: /topic/trip/{tripId}
     */
    @MessageMapping("/trip/{tripId}/update")
    @SendTo("/topic/trip/{tripId}")
    public TripUpdateMessage handleTripUpdate(
            @DestinationVariable String tripId,
            TripUpdateMessage message) {

        System.out.println("🚀 [BROADCAST] Trip: " + tripId
                + " | Action: " + message.getType()
                + " | By: " + message.getSenderEmail());
        return message;
    }

    // ── Group chat ──────────────────────────────────────────────────────────

    /**
     * Client sends to: /app/trip/{tripId}/chat
     * Server broadcasts to: /topic/chat/{tripId}
     * Also saves the message to the DB for history.
     */
    @MessageMapping("/trip/{tripId}/chat")
    @SendTo("/topic/chat/{tripId}")
    public ChatMessage handleChatMessage(
            @DestinationVariable String tripId,
            ChatMessage message) {

        message.setTripId(tripId);
        ChatMessage saved = chatMessageService.save(message); // persists + stamps timestamp

        System.out.println("💬 [CHAT] Trip: " + tripId
                + " | From: " + message.getSenderName()
                + " | Msg: " + message.getContent());

        return saved;
    }

    /**
     * REST endpoint to fetch full message history for a trip.
     * GET /collab/trips/{tripId}/messages
     */
    @GetMapping("/trips/{tripId}/messages")
    @ResponseBody
    public List<ChatMessage> getChatHistory(@PathVariable String tripId) {
        return chatMessageService.getHistory(tripId);
    }
}
