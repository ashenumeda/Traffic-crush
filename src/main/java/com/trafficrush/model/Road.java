package com.trafficrush.model;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Road {
    private final List<Lane> lanes;
    private final int totalLanes;
    
    // 1. Initialize the Lock
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    public Road(int totalLanes) {
        this.totalLanes = totalLanes;
        this.lanes = new ArrayList<>();
        for (int i = 0; i < totalLanes; i++) {
            Direction dir = (i < totalLanes / 2) ? Direction.SOUTHBOUND : Direction.NORTHBOUND;
            lanes.add(new Lane(i, dir));
        }
    }

    /**
     * WRITER METHOD: Moves a vehicle safely across lanes.
     * Blocks all readers until the move is completely finished.
     */
    public void changeLane(Vehicle vehicle, int fromLaneIndex, int toLaneIndex) {
        lock.writeLock().lock();
        try {
            lanes.get(fromLaneIndex).removeVehicle(vehicle);
            vehicle.getPosition().setX(toLaneIndex); // Update internal X coordinate
            lanes.get(toLaneIndex).addVehicle(vehicle);
        } finally {
            // ALWAYS unlock in a 'finally' block. If an error occurs above, 
            // the lock is still released, preventing a permanent game freeze (Deadlock).
            lock.writeLock().unlock();
        }
    }

    /**
     * READER METHOD: Gets a frozen snapshot of the road.
     * Allows multiple threads to read at the same time, but waits if a write is happening.
     */
    public List<Vehicle> getSnapshot() {
        lock.readLock().lock();
        try {
            List<Vehicle> snapshot = new ArrayList<>();
            for (Lane lane : lanes) {
                snapshot.addAll(lane.getVehicles());
            }
            return snapshot;
        } finally {
            lock.readLock().unlock();
        }
    }

    public List<Lane> getLanes() { return lanes; }
    public int getTotalLanes() { return totalLanes; }
}