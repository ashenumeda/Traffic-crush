package com.trafficrush.patterns.observer;

import com.trafficrush.model.Vehicle;

public interface GameEventListener {
    // We can add more events later like onCoinCollected(), onLevelUp()
    void onCollision(Vehicle v1, Vehicle v2);
}