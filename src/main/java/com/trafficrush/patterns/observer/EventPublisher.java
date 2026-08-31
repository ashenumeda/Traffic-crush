package com.trafficrush.patterns.observer;

import com.trafficrush.model.Vehicle;
import java.util.ArrayList;
import java.util.List;

public class EventPublisher {
    private final List<GameEventListener> listeners = new ArrayList<>();

    public void subscribe(GameEventListener listener) {
        listeners.add(listener);
    }

    public void unsubscribe(GameEventListener listener) {
        listeners.remove(listener);
    }

    public void notifyCollision(Vehicle v1, Vehicle v2) {
        // Broadcast the event to every class that is listening
        for (GameEventListener listener : listeners) {
            listener.onCollision(v1, v2);
        }
    }
}