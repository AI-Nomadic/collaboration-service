package com.ainomadic.collaborationservice.repository;

import com.ainomadic.collaborationservice.model.entity.ChatMessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessageEntity, UUID> {

    /** Returns all messages for a trip, oldest-first. */
    List<ChatMessageEntity> findByTripIdOrderBySentAtAsc(String tripId);
}
