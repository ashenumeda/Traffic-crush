package com.trafficrush.engine;

import com.trafficrush.model.PlayerCar;
import com.trafficrush.model.Vehicle;
import com.trafficrush.patterns.observer.GameEventListener;

public class ScoreManager implements GameEventListener {
    private final PlayerCar player;

    public ScoreManager(PlayerCar player) {
        this.player = player;
    }

    @Override
    public void onCollision(Vehicle v1, Vehicle v2) {
        // If the collision involves the player, deduct a life
        if (v1 == player || v2 == player) {
            player.loseLife();
            System.out.println("💥 BOOM! Player lost a life! Lives remaining: " + player.getLives());
            
            if (player.getLives() <= 0) {
                System.out.println("💀 GAME OVER!");
                // Later, we will trigger a State Pattern change here!
            }
        }
    }
}