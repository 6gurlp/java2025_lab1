package com.example.restaurant;

/**
 * Shared table where cooks place ready dishes and waiters pick them up.
 */
public interface OrderBoard {

    void put(Dish dish) throws InterruptedException;

    Dish take() throws InterruptedException;

    int capacity();

    int size();
}
