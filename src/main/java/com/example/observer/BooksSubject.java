package com.example.observer;

import com.example.splab.Book;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class BooksSubject implements Subject{
    @Getter
    private final List<Observer> observerList = new ArrayList<>();

    @Override
    public void registerObserver(Observer observer) {
        observerList.add(observer);
    }

    @Override
    public void unregisterObserver(Observer observer) {
        observerList.remove(observer);
    }

    @Override
    public void notifyObservers(Book book) {
        for(Observer observer : observerList){
            observer.update(book);
        }
    }

    public void add(Book book){
        notifyObservers(book);
    }
}
