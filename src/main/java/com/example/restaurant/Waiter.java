package com.example.restaurant;

/**
 * Waiter picks up dishes from the order board and "serves" them to clients.
 */
public class Waiter extends Thread {

    private final OrderBoard board;
    private final int dishesToDeliver;
    private final long deliveryDelayMillis;
    private int deliveredCount;

    public Waiter(OrderBoard board, int dishesToDeliver, long deliveryDelayMillis, String waiterName) {
        super(waiterName);
        if (dishesToDeliver < 0) {
            throw new IllegalArgumentException("Number of dishes cannot be negative");
        }
        if (deliveryDelayMillis < 0) {
            throw new IllegalArgumentException("Delay cannot be negative");
        }
        this.board = board;
        this.dishesToDeliver = dishesToDeliver;
        this.deliveryDelayMillis = deliveryDelayMillis;
    }

    @Override
    public void run() {
        int delivered = 0;
        while (delivered < dishesToDeliver) {
            try {
                Dish dish = board.take();
                if (dish == null) {
                    Thread.sleep(5L);
                    continue;
                }
                delivered++;
                Thread.sleep(deliveryDelayMillis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println(getName() + " interrupted while serving: " + e.getMessage());
                break;
            } catch (RuntimeException ex) {
                System.err.println(getName() + " failed to serve: " + ex.getMessage());
                break;
            }
        }
        deliveredCount = delivered;
    }

    public int getDeliveredCount() {
        return deliveredCount;
    }
}
