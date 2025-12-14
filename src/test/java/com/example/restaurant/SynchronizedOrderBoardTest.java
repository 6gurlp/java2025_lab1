package com.example.restaurant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class SynchronizedOrderBoardTest {

    @Test
    void allCookedDishesAreDelivered() {
        int capacity = 2;
        int cooks = 3;
        int dishesPerCook = 2;
        int waiters = 2;

        KitchenSimulation simulation = new KitchenSimulation();
        SimulationOutcome outcome = simulation.runSynchronizedScenario(
                capacity, cooks, dishesPerCook, waiters, 0L, 0L);

        int expectedDishes = cooks * dishesPerCook;
        assertEquals(expectedDishes, outcome.cooked(), "Unexpected number of cooked dishes");
        assertEquals(expectedDishes, outcome.delivered(), "Not all dishes were delivered");
        assertEquals(0, outcome.remainingOnBoard(), "Table should be empty at the end");
        assertFalse(outcome.overflowDetected(), "Synchronized board must respect its capacity");
    }
}
