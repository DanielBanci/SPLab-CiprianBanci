package com.homeenergyplanner.controller;

import com.homeenergyplanner.observer.HomeEventsSubject;
import com.homeenergyplanner.observer.SseObserver;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping("/api/events")
public class EventsController {
    private final HomeEventsSubject homeEventsSubject;

    public EventsController(HomeEventsSubject homeEventsSubject) {
        this.homeEventsSubject = homeEventsSubject;
    }

    @GetMapping(produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamEvents(){
        SseEmitter sseEmitter = new SseEmitter(0L);
        SseObserver sseObserver = new SseObserver(sseEmitter);

        homeEventsSubject.attach(sseObserver);

        sseEmitter.onCompletion(() -> homeEventsSubject.detach(sseObserver));
        sseEmitter.onTimeout(() -> homeEventsSubject.detach(sseObserver));
        sseEmitter.onError(e -> homeEventsSubject.detach(sseObserver));

        return sseEmitter;
    }
}
