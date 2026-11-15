package com.example.controllers;

import com.example.observer.BooksSubject;
import com.example.observer.SseObserver;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyEmitter;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
public class BookSseController {
    private BooksSubject allBooksSubject;

    public BookSseController(BooksSubject booksSubject){
        allBooksSubject = booksSubject;
    }

    @RequestMapping("/books-sse")
    public ResponseBodyEmitter getBooksSse() {
        final SseEmitter emitter = new SseEmitter(0L);
        allBooksSubject.registerObserver(new SseObserver(emitter));
        return emitter;
    }
}
