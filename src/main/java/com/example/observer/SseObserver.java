package com.example.observer;

import com.example.splab.Book;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;

public class SseObserver implements Observer{

    private SseEmitter sseEmitter;

    public SseObserver(SseEmitter sseEmitter){
        this.sseEmitter = sseEmitter;
    }

    @Override
    public void update(Book book) {
        try {
            sseEmitter.send(book, MediaType.APPLICATION_JSON);
        }catch (IOException e){
            sseEmitter.completeWithError(e);
        }

    }
}
