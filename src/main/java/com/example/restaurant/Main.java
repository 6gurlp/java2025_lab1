package com.example.restaurant;

/**
 * Entry point demonstrating unsafe and synchronized restaurant simulations.
 */
public class Main {

    public static void main(String[] args) {
        KitchenSimulation simulation = new KitchenSimulation();

        int unsafeCapacity = 1;
        int unsafeCooks = 2;
        int unsafeDishesPerCook = 1;
        long unsafeCookDelay = 5L;

        SimulationOutcome unsafeOutcome =
                simulation.runUnsafeScenario(unsafeCapacity, unsafeCooks, unsafeDishesPerCook, unsafeCookDelay);
        System.out.println("Unsafe scenario: cooked=" + unsafeOutcome.cooked()
                + ", on table=" + unsafeOutcome.remainingOnBoard()
                + ", overflow=" + unsafeOutcome.overflowDetected());

        int safeCapacity = 3;
        int cooks = 3;
        int dishesPerCook = 3;
        int waiters = 2;
        long cookingDelayMillis = 10L;
        long servingDelayMillis = 5L;

        SimulationOutcome safeOutcome = simulation.runSynchronizedScenario(
                safeCapacity, cooks, dishesPerCook, waiters, cookingDelayMillis, servingDelayMillis);

        System.out.println("Synchronized scenario: cooked=" + safeOutcome.cooked()
                + ", delivered=" + safeOutcome.delivered()
                + ", remaining=" + safeOutcome.remainingOnBoard()
                + ", overflow=" + safeOutcome.overflowDetected());
    }
}
