package com.example.restaurant;

/**
 * Cook prepares dishes and places them on the order board.
 */
public class Cook implements Runnable {

    private final OrderBoard board;
    private final int dishesToCook;
    private final long cookingDelayMillis;
    private final String cookName;

    public Cook(OrderBoard board, int dishesToCook, long cookingDelayMillis, String cookName) {
        if (dishesToCook < 0) {
            throw new IllegalArgumentException("Number of dishes cannot be negative");
        }
        if (cookingDelayMillis < 0) {
            throw new IllegalArgumentException("Delay cannot be negative");
        }
        this.board = board;
        this.dishesToCook = dishesToCook;
        this.cookingDelayMillis = cookingDelayMillis;
        this.cookName = cookName;
    }

    @Override
    public void run() {
        for (int i = 0; i < dishesToCook; i++) {
            Dish dish = new Dish(i, cookName + "-dish-" + i);
            try {
                Thread.sleep(cookingDelayMillis);
                board.put(dish);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println(cookName + " interrupted while cooking: " + e.getMessage());
                return;
            } catch (RuntimeException ex) {
                System.err.println(cookName + " failed to place dish: " + ex.getMessage());
                return;
            }
        }
    }
}
