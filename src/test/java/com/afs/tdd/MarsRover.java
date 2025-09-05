package com.afs.tdd;

import java.util.Arrays;
import java.util.List;

public class MarsRover {
    int x;
    int y;
    String direction;

    List<String> directions = Arrays.asList(DirectionEnum.N.name(), DirectionEnum.E.name(), DirectionEnum.S.name(), DirectionEnum.W.name());

    public MarsRover(int x, int y, String direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }

    public void batchMove(List<String> commands) {
        commands.forEach(this::move);
    }

    public void move(String command) {
        DirectionEnum directionEnum = DirectionEnum.valueOf(direction);
        switch (command) {
            case "M":
                switch (directionEnum) {
                    case N:
                        y += 1;
                        break;
                    case S:
                        y -= 1;
                        break;
                    case E:
                        x += 1;
                        break;
                    case W:
                        x -= 1;
                        break;
                }
                break;
            case "L":
                direction = directions.get((directions.indexOf(direction) + 3) % 4);
                break;
            case "R":
                direction = directions.get((directions.indexOf(direction) + 1) % 4);
                break;
            case "B":
                switch (directionEnum) {
                    case N:
                        y -= 1;
                        break;
                    case S:
                        y += 1;
                        break;
                    case E:
                        x -= 1;
                        break;
                    case W:
                        x += 1;
                        break;
                }
                break;
        }
    }
}
