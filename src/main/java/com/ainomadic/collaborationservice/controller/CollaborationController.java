package com.ainomadic.collaborationservice.controller;

import com.ainomadic.collaborationservice.model.dto.TripUpdateMessage;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class CollaborationController {

    /**
     * Handles real-time trip updates (Activities, Hotels, etc.)
     * Client sends to: /app/trip/{tripId}/update
     * Server broadcasts to: /topic/trip/{tripId}
     */
    @MessageMapping("/trip/{tripId}/update")
    @SendTo("/topic/trip/{tripId}")
    public TripUpdateMessage handleTripUpdate(
            @DestinationVariable String tripId,
            TripUpdateMessage message) {

        // Log the activity to the console to confirm real-time syncing
        System.out.println("🚀 [BROADCAST] Trip: " + tripId +
                " | Action: " + message.getType() +
                " | By: " + message.getSenderEmail());

        return message; // This return value is what gets sent to all subscribers
    }
}
