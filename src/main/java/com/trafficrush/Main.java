package com.trafficrush;

import com.trafficrush.engine.GameEngine;
import com.trafficrush.model.VehicleType;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting TrafficRush Engine...\n");

        GameEngine engine = GameEngine.getInstance();

        // Spawn a slow LORRY at Y=10
        engine.spawnAndScheduleNPC(VehicleType.LORRY, 0, 12);
        
        // Spawn a fast BIKE behind it at Y=12. 
        // The BIKE will catch up and crash into the LORRY!
        engine.spawnAndScheduleNPC(VehicleType.BIKE, 0, 10);

        // Let the simulation run for 5 seconds so the crash has time to happen
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        engine.shutdown();
        System.out.println("\nGame Over.");
    }
}