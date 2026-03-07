package com.ainomadic.collaborationservice.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatMessage {
    private String tripId;
    private String senderEmail;
    private String senderName;
    private String content;
    private String timestamp; // ISO-8601 string stamped by server
}
