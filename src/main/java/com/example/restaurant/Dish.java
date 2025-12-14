package com.example.restaurant;

import java.util.Objects;

/**
 * Simple value object representing a prepared dish.
 */
public final class Dish {
    private final int id;
    private final String name;

    public Dish(int id, String name) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "name");
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Dish{" + "id=" + id + ", name='" + name + '\'' + '}';
    }
}
