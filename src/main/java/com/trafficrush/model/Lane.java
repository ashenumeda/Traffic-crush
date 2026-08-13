package com.trafficrush.model;

import java.util.ArrayList;
import java.util.List;

public class Lane {
    private final int index;
    private final Direction direction;
    private final List<Vehicle> vehicles;

    public Lane(int index, Direction direction) {
        this.index = index;
        this.direction = direction;
        // Naive list for Day 2. We will upgrade this on Day 4 to handle threads!
        this.vehicles = new ArrayList<>(); 
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
    }

    // Getters
    public int getIndex() { return index; }
    public Direction getDirection() { return direction; }
    public List<Vehicle> getVehicles() { return vehicles; }
}