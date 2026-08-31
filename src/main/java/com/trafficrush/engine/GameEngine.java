package com.trafficrush.engine;

import com.trafficrush.model.*;
import com.trafficrush.patterns.factory.VehicleFactory;
import com.trafficrush.patterns.observer.EventPublisher;
import com.trafficrush.threading.VehicleMoveTask;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class GameEngine {
    private static GameEngine instance;

    private final Road road;
    private final ScheduledExecutorService threadPool;
    private final CollisionDetector collisionDetector;
    private final Thread collisionThread;
    
    // NEW: Add references for our core game components
    private final EventPublisher eventPublisher;
    private final PlayerCar player;
    private final ScoreManager scoreManager;

    private GameEngine() {
        this.road = new Road(6);
        this.threadPool = Executors.newScheduledThreadPool(10);
        
        // 1. Create the Event Publisher (The Radio Tower)
        this.eventPublisher = new EventPublisher();
        
        // 2. Create the Player and place them in Lane 2, near the bottom (Y=20)
        this.player = new PlayerCar(new Position(2, 20));
        this.road.getLanes().get(2).addVehicle(this.player);
        
        // 3. Create the ScoreManager and subscribe it to the Publisher
        this.scoreManager = new ScoreManager(this.player);
        this.eventPublisher.subscribe(this.scoreManager);
        
        // 4. Pass the Publisher to the Collision Detector so it can broadcast
        this.collisionDetector = new CollisionDetector(this.road, this.eventPublisher);
        this.collisionThread = new Thread(this.collisionDetector, "Collision-Thread");
        this.collisionThread.start();
    }

    public static synchronized GameEngine getInstance() {
        if (instance == null) {
            instance = new GameEngine();
        }
        return instance;
    }
    
    // Getter for the player so we can control it later
    public PlayerCar getPlayer() {
        return player;
    }

    public void spawnAndScheduleNPC(VehicleType type, int laneIndex, int startY) {
        Lane lane = road.getLanes().get(laneIndex);
        Vehicle npc = VehicleFactory.createVehicle(type, new Position(laneIndex, startY), lane.getDirection());
        lane.addVehicle(npc);
        long delayInMilliseconds = 1000 / npc.getBaseSpeed();
        VehicleMoveTask moveTask = new VehicleMoveTask(npc);
        threadPool.scheduleAtFixedRate(moveTask, 0, delayInMilliseconds, TimeUnit.MILLISECONDS);
    }

    public void shutdown() {
        collisionDetector.stop();
        threadPool.shutdown();
        System.out.println("Game Engine shut down.");
    }
}
