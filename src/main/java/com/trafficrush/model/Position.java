package com.trafficrush.model;

public class Position {
    private int x; // Lane index
    private int y; // Row index along the road

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Getters and Setters
    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }
}
