package com.trafficrush.model;

import java.util.ArrayList;
import java.util.List;

public class PlayerCar extends Vehicle {
    private int lives;
    private int score;
    // Composition: The player car maintains a list of string-based buffs for now 
    // (We will upgrade this to the Decorator pattern on Day 6!)
    private final List<String> activeBuffs;

    public PlayerCar(Position position) {
        // Player starts facing NORTHBOUND with a base speed of 0 (stopped)
        super(position, 0, Direction.NORTHBOUND);
        this.lives = 3;      // Start with 3 lives
        this.score = 0;      // Start with 0 points
        this.activeBuffs = new ArrayList<>();
    }

    @Override
    public char getSymbol() {
        return 'P'; // Symbol representing the Player's car
    }

    // Overriding the default move behavior because the player moves via user input commands, 
    // not automatically forward like NPC vehicles
    @Override
    public void move() {
        // Left blank intentionally for Day 1. 
        // The movement logic will be decoupled via the Command pattern later!
    }

    // Game state mutators
    public void loseLife() {
        if (this.lives > 0) {
            this.lives--;
        }
    }

    public void addPoints(int points) {
        this.score += points;
    }

    // Getters and Setters
    public int getLives() { return lives; }
    public int getScore() { return score; }
    public List<String> getActiveBuffs() { return activeBuffs; }
}
