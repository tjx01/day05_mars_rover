package com.afs.tdd;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MarsRover {
    int x;
    int y;
    String direction;

    List<String> directions = Arrays.asList("N", "E", "S", "W");

    public MarsRover(int x, int y, String direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }

    public void move(String command) {
        if (command.equals("M")) {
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
        } else if (command.equals("L")) {
            direction = directions.get((directions.indexOf(direction) + 3) % 4);
        } else if (command.equals("R")) {
            direction = directions.get((directions.indexOf(direction) + 1) % 4);
        }
    }
}
