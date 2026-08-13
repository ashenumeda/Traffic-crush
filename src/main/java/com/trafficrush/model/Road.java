package com.trafficrush.model;

import java.util.ArrayList;
import java.util.List;

public class Road {
    private final List<Lane> lanes;
    private final int totalLanes;

    public Road(int totalLanes) {
        this.totalLanes = totalLanes;
        this.lanes = new ArrayList<>();
        
        // Setup lanes automatically based on the requested size
        for (int i = 0; i < totalLanes; i++) {
            // First half of the lanes go SOUTHBOUND (towards player)
            // Second half go NORTHBOUND (away from player/oncoming)
            Direction dir = (i < totalLanes / 2) ? Direction.SOUTHBOUND : Direction.NORTHBOUND;
            lanes.add(new Lane(i, dir));
        }
    }

    /**
     * Gets a snapshot of all vehicles currently on the road across all lanes.
     */
    public List<Vehicle> getAllVehicles() {
        List<Vehicle> allVehicles = new ArrayList<>();
        for (Lane lane : lanes) {
            allVehicles.addAll(lane.getVehicles());
        }
        return allVehicles;
    }

    // Getters
    public List<Lane> getLanes() { return lanes; }
    public int getTotalLanes() { return totalLanes; }
}