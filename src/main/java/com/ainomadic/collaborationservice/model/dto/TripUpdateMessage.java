package com.ainomadic.collaborationservice.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TripUpdateMessage {
    private String senderEmail;
    private String tripId;
    private UpdateType type;
    private Object payload; // Holds the dynamic data like Activity, Hotel, or Indices

    public enum UpdateType {
        // 🧩 Activity Events
        ACTIVITY_ADDED,
        ACTIVITY_UPDATED,
        ACTIVITY_REMOVED,
        ACTIVITY_REORDERED,
        ACTIVITY_MOVED,

        // 🏨 Accommodation Events
        HOTEL_UPDATED,
        HOTEL_REMOVED,

        // 📅 Trip Structure & Structure Events
        DAY_ADDED,
        DAY_REMOVED,
        DAY_UPDATED,
        DAYS_REORDERED,
        TRIP_RENAMED,

        // 👥 Presence
        USER_JOINED
    }
}