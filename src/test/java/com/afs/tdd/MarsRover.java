package com.afs.tdd;

public class MarsRover {
    int x;
    int y;
    String direction;
    public MarsRover(int x, int y, String direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }

    public void move(char command) {
        this.y ++;
    }
}
