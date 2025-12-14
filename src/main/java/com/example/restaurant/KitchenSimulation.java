package com.example.restaurant;

import java.util.ArrayList;
import java.util.List;

/**
 * Runs both unsafe and synchronized simulations of the restaurant kitchen.
 */
public class KitchenSimulation {

    public SimulationOutcome runUnsafeScenario(int capacity, int cooksCount, int dishesPerCook, long cookingDelayMillis) {
        UnsafeOrderBoard board = new UnsafeOrderBoard(capacity);
        List<Thread> cooks = new ArrayList<>();
        for (int i = 0; i < cooksCount; i++) {
            Cook cook = new Cook(board, dishesPerCook, cookingDelayMillis, "UnsafeCook-" + i);
            cooks.add(new Thread(cook, "UnsafeCookThread-" + i));
        }
        startAndJoin(cooks);
        int cooked = cooksCount * dishesPerCook;
        return new SimulationOutcome(cooked, 0, board.size(), board.isOverflowDetected());
    }

    public SimulationOutcome runSynchronizedScenario(int capacity,
                                                     int cooksCount,
                                                     int dishesPerCook,
                                                     int waitersCount,
                                                     long cookingDelayMillis,
                                                     long servingDelayMillis) {
        SynchronizedOrderBoard board = new SynchronizedOrderBoard(capacity);
        List<Thread> cooks = new ArrayList<>();
        for (int i = 0; i < cooksCount; i++) {
            Cook cook = new Cook(board, dishesPerCook, cookingDelayMillis, "Cook-" + i);
            cooks.add(new Thread(cook, "CookThread-" + i));
        }

        int totalDishes = cooksCount * dishesPerCook;
        List<Waiter> waiters = new ArrayList<>();
        int baseQuota = totalDishes / waitersCount;
        int remainder = totalDishes % waitersCount;
        for (int i = 0; i < waitersCount; i++) {
            int toDeliver = baseQuota + (i < remainder ? 1 : 0);
            Waiter waiter = new Waiter(board, toDeliver, servingDelayMillis, "Waiter-" + i);
            waiters.add(waiter);
        }

        startThreads(waiters);
        startThreads(cooks);
        joinThreads(cooks);
        joinThreads(waiters);

        int delivered = waiters.stream().mapToInt(Waiter::getDeliveredCount).sum();
        return new SimulationOutcome(totalDishes, delivered, board.size(), board.getMaxObservedSize() > capacity);
    }

    private void startAndJoin(List<Thread> threads) {
        startThreads(threads);
        joinThreads(threads);
    }

    private void startThreads(List<? extends Thread> threads) {
        for (Thread thread : threads) {
            thread.start();
        }
    }

    private void joinThreads(List<? extends Thread> threads) {
        for (Thread thread : threads) {
            boolean interrupted = false;
            try {
                thread.join();
            } catch (InterruptedException e) {
                interrupted = true;
                System.err.println("Interrupted while waiting for " + thread.getName());
                Thread.currentThread().interrupt();
            }
            if (interrupted) {
                break;
            }
        }
    }
}
