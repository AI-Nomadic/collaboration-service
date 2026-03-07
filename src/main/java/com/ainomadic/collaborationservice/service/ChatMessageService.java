package com.ainomadic.collaborationservice.service;

import com.ainomadic.collaborationservice.model.dto.ChatMessage;
import com.ainomadic.collaborationservice.model.entity.ChatMessageEntity;
import com.ainomadic.collaborationservice.repository.ChatMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatMessageService {

    private final ChatMessageRepository repository;

    /**
     * Persist an incoming chat message and return the DTO with server-stamped
     * timestamp.
     */
    public ChatMessage save(ChatMessage dto) {
        Instant now = Instant.now();
        ChatMessageEntity entity = new ChatMessageEntity(
                dto.getTripId(),
                dto.getSenderEmail(),
                dto.getSenderName(),
                dto.getContent(),
                now);
        repository.save(entity);
        dto.setTimestamp(now.toString());
        return dto;
    }

    /** Fetch full message history for a trip, oldest-first. */
    public List<ChatMessage> getHistory(String tripId) {
        return repository.findByTripIdOrderBySentAtAsc(tripId)
                .stream()
                .map(e -> {
                    ChatMessage dto = new ChatMessage();
                    dto.setTripId(e.getTripId());
                    dto.setSenderEmail(e.getSenderEmail());
                    dto.setSenderName(e.getSenderName());
                    dto.setContent(e.getContent());
                    dto.setTimestamp(e.getSentAt().toString());
                    return dto;
                })
                .toList();
    }
}
