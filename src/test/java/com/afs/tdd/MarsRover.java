package com.afs.tdd;

import java.util.List;

public class MarsRover {
    public static final String M = "M";
    public static final String B = "B";
    public static final String L = "L";
    public static final String R = "R";
    int x;
    int y;
    DirectionEnum direction;

    public MarsRover(int x, int y, String direction) {
        this(x, y, DirectionEnum.valueOf(direction));
    }

    public MarsRover(int x, int y, DirectionEnum direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }

    public void batchMove(List<String> commands) {
        commands.forEach(this::move);
    }

    public void move(String command) {
        if (command == null || command.length() != 1) {
            throw new IllegalArgumentException("Invalid command: " + command);
        }
        switch (command) {
            case M:
                forward();
                break;
            case B:
                backward();
                break;
            case L:
                direction = direction.left();
                break;
            case R:
                direction = direction.right();
                break;
            default:
                throw new IllegalArgumentException("Unsupported command: " + command);
        }
    }

    private void forward() {
        x += direction.dx();
        y += direction.dy();
    }

    private void backward() {
        x -= direction.dx();
        y -= direction.dy();
    }
}
