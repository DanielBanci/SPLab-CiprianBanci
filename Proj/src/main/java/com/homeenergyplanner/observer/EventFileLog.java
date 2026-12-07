package com.homeenergyplanner.observer;

import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.format.DateTimeFormatter;

@Component
public class EventFileLog implements Observer{
    private static final Logger log = LoggerFactory.getLogger(EventFileLog.class);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final HomeEventsSubject eventsSubject;
    private final Path logFilePath;

    public EventFileLog(HomeEventsSubject eventsSubject,
                        @Value("${app.events.log-file:logs/events.log}") Path logFilePath) {
        this.eventsSubject = eventsSubject;
        this.logFilePath = logFilePath;
        this.eventsSubject.attach(this);
    }

    @Override
    public synchronized void update(HomeEvent homeEvent) {
        String timestamp = homeEvent.getLocalDateTime() != null
                ? homeEvent.getLocalDateTime().format(formatter)
                : "";
        String line = String.format("[%s] %s - %s%n", timestamp,
                homeEvent.getEventType(), homeEvent.getMessage());

        try {
            Path parent = logFilePath.getParent();
            if(parent != null){
                Files.createDirectories(parent);
            }
            Files.writeString(logFilePath, line, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            log.error("Failed to write event to log file {}", logFilePath, e);
        }
    }

    @PreDestroy
    public void cleanup(){
        eventsSubject.detach(this);
    }
}
