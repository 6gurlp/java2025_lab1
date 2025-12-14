package com.example.restaurant;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

/**
 * Intentionally not thread-safe implementation used to demonstrate incorrect behavior without synchronization.
 */
public class UnsafeOrderBoard implements OrderBoard {

    private final int capacity;
    private final Deque<Dish> queue = new ArrayDeque<>();
    private volatile boolean overflowDetected;

    public UnsafeOrderBoard(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
    }

    @Override
    public void put(Dish dish) {
        Objects.requireNonNull(dish, "dish");
        // No synchronization: a capacity check is useless here because other threads
        // can change the queue between this check and the add operation.
        if (queue.size() >= capacity) {
            overflowDetected = true;
        }
        Thread.yield();
        queue.addLast(dish);
    }

    @Override
    public Dish take() {
        if (queue.isEmpty()) {
            return null;
        }
        return queue.removeFirst();
    }

    @Override
    public int capacity() {
        return capacity;
    }

    @Override
    public int size() {
        return queue.size();
    }

    public boolean isOverflowDetected() {
        return overflowDetected || queue.size() > capacity;
    }
}
