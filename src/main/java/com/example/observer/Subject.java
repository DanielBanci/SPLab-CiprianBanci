package com.example.observer;

import com.example.splab.Book;

public interface Subject {
    void registerObserver(Observer observer);
    void unregisterObserver(Observer observer);
    void notifyObservers(Book book);
}
