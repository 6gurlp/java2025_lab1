package com.example.restaurant;

/**
 * Aggregated information about a simulation run.
 */
public record SimulationOutcome(int cooked, int delivered, int remainingOnBoard, boolean overflowDetected) {
}
