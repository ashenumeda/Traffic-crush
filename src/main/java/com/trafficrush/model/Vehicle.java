package com.trafficrush.model;

public abstract class Vehicle implements Movable, Renderable {
    // Encapsulation: Protected fields so subclasses can access them directly
    protected Position position;
    protected int baseSpeed;
    protected Direction direction;

    public Vehicle(Position position, int baseSpeed, Direction direction) {
        this.position = position;
        this.baseSpeed = baseSpeed;
        this.direction = direction;
    }

    // A shared method: All vehicles move forward depending on their direction
    @Override
    public void move() {
        if (direction == Direction.SOUTHBOUND) {
            position.setY(position.getY() + 1); // Moving down the grid
        } else {
            position.setY(position.getY() - 1); // Moving up the grid
        }
    }

    // Polymorphic method: Every subclass must implement its own visual icon
    @Override
    public abstract char getSymbol();

    // Getters and Setters
    public Position getPosition() { return position; }
    public int getBaseSpeed() { return baseSpeed; }
    public Direction getDirection() { return direction; }
}
