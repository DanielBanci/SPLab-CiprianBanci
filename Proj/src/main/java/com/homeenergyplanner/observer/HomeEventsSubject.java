package com.homeenergyplanner.observer;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class HomeEventsSubject implements Subject{
    private final List<Observer> observerList;

    public HomeEventsSubject(){
        observerList = new CopyOnWriteArrayList<>();
    }

    @Override
    public void attach(Observer observer) {
        observerList.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observerList.remove(observer);
    }

    @Override
    public void notifyObservers(HomeEvent homeEvent) {
        for(Observer o : observerList){
            o.update(homeEvent);
        }
    }
}
