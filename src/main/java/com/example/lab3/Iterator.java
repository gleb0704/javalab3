package com.example.lab3;

public interface Iterator {
    boolean hasNext();
    Object next();
    Object preview();
    boolean hasPreview();
    int getCurrentIndex();
    void reset();
    void last(); // Добавьте этот метод
}