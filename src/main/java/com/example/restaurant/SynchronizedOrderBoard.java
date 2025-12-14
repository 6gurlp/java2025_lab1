package com.example.restaurant;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

/**
 * Thread-safe order board that relies on intrinsic locks and wait/notify.
 */
public class SynchronizedOrderBoard implements OrderBoard {

    private final int capacity;
    private final Deque<Dish> queue = new ArrayDeque<>();
    private int maxObservedSize;

    public SynchronizedOrderBoard(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
    }

    @Override
    public synchronized void put(Dish dish) throws InterruptedException {
        Objects.requireNonNull(dish, "dish");
        while (queue.size() >= capacity) {
            wait();
        }
        queue.addLast(dish);
        trackMax();
        notifyAll();
    }

    @Override
    public synchronized Dish take() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        Dish dish = queue.removeFirst();
        notifyAll();
        return dish;
    }

    @Override
    public int capacity() {
        return capacity;
    }

    @Override
    public synchronized int size() {
        return queue.size();
    }

    public synchronized int getMaxObservedSize() {
        return maxObservedSize;
    }

    private void trackMax() {
        if (queue.size() > maxObservedSize) {
            maxObservedSize = queue.size();
        }
    }
}
