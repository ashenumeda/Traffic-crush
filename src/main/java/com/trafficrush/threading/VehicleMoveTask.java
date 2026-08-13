package com.trafficrush.threading;

import com.trafficrush.model.Vehicle;

public class VehicleMoveTask implements Runnable {
    private final Vehicle vehicle;

    public VehicleMoveTask(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    @Override
    public void run() {
        // 1. Move the vehicle
        vehicle.move();
        
        // 2. A temporary print statement so we can visually prove threads are working!
        // We will remove this when we build the real console renderer.
        System.out.println(vehicle.getSymbol() + " moved to Y: " + 
                           vehicle.getPosition().getY() + 
                           " | Executed by: " + Thread.currentThread().getName());
    }
}