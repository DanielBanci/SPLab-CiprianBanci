package com.homeenergyplanner.observer;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class HomeEvent {
    private final String eventType;
    private final String message;
    private final Object payload;
    private final LocalDateTime localDateTime;

    public HomeEvent(String eventType, String message, Object payload, LocalDateTime localDateTime) {
        this.eventType = eventType;
        this.message = message;
        this.payload = payload;
        this.localDateTime = localDateTime;
    }
}
