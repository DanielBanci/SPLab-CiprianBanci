package com.homeenergyplanner.command;

public interface Command<T> {
    T execute();
}
