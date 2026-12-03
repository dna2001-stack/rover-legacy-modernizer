package com.nayan.rover;

public enum Direction {
    NORTH('N', 0, 1),
    EAST('E', 1, 0),
    SOUTH('S', 0, -1),
    WEST('W', -1, 0);

    private final char code;
    private final int dx;
    private final int dy;

    Direction(char code, int dx, int dy) {
        this.code = code;
        this.dx = dx;
        this.dy = dy;
    }

    public static Direction fromCode(char code) {
        for (Direction direction : values()) {
            if (direction.code == code) {
                return direction;
            }
        }
        throw new IllegalArgumentException("Invalid direction: " + code);
    }

    public Direction turnLeft() {
        Direction[] all = values();
        return all[(ordinal() + 3) % all.length];
    }

    public Direction turnRight() {
        Direction[] all = values();
        return all[(ordinal() + 1) % all.length];
    }

    public char code() {
        return code;
    }

    public int dx() {
        return dx;
    }

    public int dy() {
        return dy;
    }
}
