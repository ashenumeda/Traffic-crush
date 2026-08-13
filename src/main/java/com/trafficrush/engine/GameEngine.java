package com.trafficrush.engine;

import com.trafficrush.model.*;
import com.trafficrush.patterns.factory.VehicleFactory;
import com.trafficrush.threading.VehicleMoveTask;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class GameEngine {
    // 1. Singleton Instance
    private static GameEngine instance;

    private final Road road;
    // 2. The Thread Pool
    private final ScheduledExecutorService threadPool;

    // Private constructor prevents anyone else from calling 'new GameEngine()'
    private GameEngine() {
        this.road = new Road(6);
        // We allow up to 10 threads to share the workload of moving vehicles
        this.threadPool = Executors.newScheduledThreadPool(10);
    }

    // Thread-safe Singleton access
    public static synchronized GameEngine getInstance() {
        if (instance == null) {
            instance = new GameEngine();
        }
        return instance;
    }

    /**
     * Spawns a vehicle and immediately schedules its continuous movement.
     */
    public void spawnAndScheduleNPC(VehicleType type, int laneIndex, int startY) {
        Lane lane = road.getLanes().get(laneIndex);
        
        // Create the vehicle using our Factory from Day 2
        Vehicle npc = VehicleFactory.createVehicle(type, new Position(laneIndex, startY), lane.getDirection());
        lane.addVehicle(npc);

        // Calculate how fast it should move (lower delay = faster)
        // E.g., Bike baseSpeed is 3, so delay is 1000/3 = 333ms. Lorry is 1000/1 = 1000ms.
        long delayInMilliseconds = 1000 / npc.getBaseSpeed();

        // Wrap the vehicle in our Runnable task
        VehicleMoveTask moveTask = new VehicleMoveTask(npc);

        // Tell the thread pool to execute this task repeatedly
        threadPool.scheduleAtFixedRate(moveTask, 0, delayInMilliseconds, TimeUnit.MILLISECONDS);
    }

    // A method to safely shut down the threads when the game ends
    public void shutdown() {
        threadPool.shutdown();
        System.out.println("Game Engine shut down.");
    }
}
