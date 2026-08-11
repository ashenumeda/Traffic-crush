package com.trafficrush.model;

public class Lorry extends Vehicle {
    public Lorry(Position position, Direction direction) {
        // Lorries have a slower base speed of 1
        super(position, 1, direction);
    }

    @Override
    public char getSymbol() {
        return 'L'; // Symbol representing a lorry
    }
}