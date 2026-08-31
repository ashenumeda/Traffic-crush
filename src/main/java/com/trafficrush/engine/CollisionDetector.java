package com.trafficrush.engine;

import com.trafficrush.model.Vehicle;
import com.trafficrush.model.Road;
import com.trafficrush.model.PlayerCar;
import com.trafficrush.patterns.observer.EventPublisher; // 1. Add import

import java.util.List;

public class CollisionDetector implements Runnable {
    private final Road road;
    private final EventPublisher publisher; // 2. Add publisher reference
    private volatile boolean running = true;

    // 3. Update constructor to require the publisher
    public CollisionDetector(Road road, EventPublisher publisher) {
        this.road = road;
        this.publisher = publisher;
    }

    @Override
    public void run() {
        while (running) {
            List<Vehicle> allVehicles = road.getSnapshot();

            for (int i = 0; i < allVehicles.size(); i++) {
                for (int j = i + 1; j < allVehicles.size(); j++) {
                    Vehicle v1 = allVehicles.get(i);
                    Vehicle v2 = allVehicles.get(j);

                    if (v1.getPosition().getX() == v2.getPosition().getX() &&
                        v1.getPosition().getY() == v2.getPosition().getY()) {
                        
                        boolean isPlayerInvolved = (v1 instanceof PlayerCar) || (v2 instanceof PlayerCar);
                        
                        if (isPlayerInvolved) {
                            // 4. BROADCAST THE EVENT! (No more System.out.print here)
                            publisher.notifyCollision(v1, v2);
                        }
                    }
                }
            }

            try { Thread.sleep(100); } 
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                running = false;
            }
        }
    }

    public void stop() { this.running = false; }
}