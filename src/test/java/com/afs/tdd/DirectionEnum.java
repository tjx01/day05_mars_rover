package com.afs.tdd;

public enum DirectionEnum {
    N(0, 1),
    E(1, 0),
    S(0, -1),
    W(-1, 0);

    private final int dx;
    private final int dy;

    DirectionEnum(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public int dx() {
        return dx;
    }

    public int dy() {
        return dy;
    }

    public DirectionEnum left() {
        return values()[(ordinal() + 3) % 4];
    }

    public DirectionEnum right() {
        return values()[(ordinal() + 1) % 4];
    }
}
