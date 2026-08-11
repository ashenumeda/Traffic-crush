package com.trafficrush.model;

public class Car extends Vehicle {
    public Car(Position position, Direction direction) {
        // Cars have a middle-ground base speed of 2
        super(position, 2, direction); 
    }

    @Override
    public char getSymbol() {
        return 'C'; // Symbol representing a normal NPC car
    }
}