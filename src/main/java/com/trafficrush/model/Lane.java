package com.trafficrush.model;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList; // 1. Add this import

public class Lane {
    private final int index;
    private final Direction direction;
    private final List<Vehicle> vehicles;

    public Lane(int index, Direction direction) {
        this.index = index;
        this.direction = direction;
        // 2. Upgrade to a thread-safe concurrent collection!
        this.vehicles = new CopyOnWriteArrayList<>(); 
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
    }

    // Getters remain the same
    public int getIndex() { return index; }
    public Direction getDirection() { return direction; }
    public List<Vehicle> getVehicles() { return vehicles; }
}