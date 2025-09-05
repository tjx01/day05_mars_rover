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
        if (command == 'M') {
            switch (direction) {
                case "N":
                    y += 1;
                    break;
                case "S":
                    y -= 1;
                    break;
                case "E":
                    x += 1;
                    break;
                case "W":
                    x -= 1;
                    break;
            }
        }
    }
}
