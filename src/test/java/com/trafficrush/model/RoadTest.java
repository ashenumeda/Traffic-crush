package com.trafficrush.model;

import com.trafficrush.patterns.factory.VehicleFactory;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RoadTest {

    @Test
    void testRoadInitialization() {
        // Arrange & Act
        Road road = new Road(6);

        // Assert
        assertEquals(6, road.getTotalLanes(), "Road should initialize with 6 lanes");
        
        // The first half (lanes 0-2) should be SOUTHBOUND (towards player)
        assertEquals(Direction.SOUTHBOUND, road.getLanes().get(0).getDirection());
        assertEquals(Direction.SOUTHBOUND, road.getLanes().get(2).getDirection());

        // The second half (lanes 3-5) should be NORTHBOUND (away from player)
        assertEquals(Direction.NORTHBOUND, road.getLanes().get(3).getDirection());
        assertEquals(Direction.NORTHBOUND, road.getLanes().get(5).getDirection());
    }

    @Test
    void testVehicleFactoryAndAddingToLane() {
        // Arrange: Use our Factory from Day 2 to make a Lorry
        Vehicle lorry = VehicleFactory.createVehicle(VehicleType.LORRY, new Position(1, 0), Direction.SOUTHBOUND);
        Road road = new Road(6);

        // Act: Add it to lane 1
        road.getLanes().get(1).addVehicle(lorry);

        // Assert
        assertEquals(1, road.getAllVehicles().size(), "Road should contain exactly 1 vehicle");
        assertEquals('L', road.getAllVehicles().get(0).getSymbol(), "Vehicle symbol should be L for Lorry");
        assertEquals(1, lorry.getBaseSpeed(), "Lorry should have a base speed of 1");
    }
}