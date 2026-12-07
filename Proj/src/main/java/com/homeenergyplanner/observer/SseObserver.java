package com.homeenergyplanner.observer;

import org.springframework.http.MediaType;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;

public class SseObserver implements Observer{
    private final SseEmitter sseEmitter;

    public SseObserver(SseEmitter sseEmitter) {
        this.sseEmitter = sseEmitter;
    }

    @Override
    public void update(HomeEvent homeEvent) {
        try {
            sseEmitter.send(homeEvent, MediaType.APPLICATION_JSON);
        } catch (IOException e) {
            sseEmitter.completeWithError(e);
        }
    }
}
