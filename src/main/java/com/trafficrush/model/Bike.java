package com.trafficrush.model;

public class Bike extends Vehicle {
    public Bike(Position position, Direction direction) {
        // Bikes have a lower base speed of 3
        super(position, 3, direction);
    }

    @Override
    public char getSymbol() {
        return 'B'; // Symbol representing a bike
    }
}