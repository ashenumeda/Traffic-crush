package com.trafficrush.patterns.factory;

import com.trafficrush.model.* /* Imports all our vehicles and enums */;

public class VehicleFactory {

    /**
     * Creates and returns a specific Vehicle subclass based on the requested VehicleType.
     * * @param type      The type of vehicle to spawn (CAR, BIKE, LORRY, PLAYER)
     * @param position  The starting X, Y coordinates
     * @param direction The direction the vehicle will face
     * @return A new instance of a Vehicle subclass
     */
    public static Vehicle createVehicle(VehicleType type, Position position, Direction direction) {
        // Using Java 14+ Enhanced Switch Expression
        // Notice there are no "break;" statements needed, and it returns the value directly!
        return switch (type) {
            case CAR -> new Car(position, direction);
            case BIKE -> new Bike(position, direction);
            case LORRY -> new Lorry(position, direction);
            case PLAYER -> {
                // Player ignores the passed direction and always faces NORTHBOUND by default,
                // so we just pass the position to its specific constructor.
                yield new PlayerCar(position); 
            }
        };
    }
}
