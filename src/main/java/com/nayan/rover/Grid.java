package com.nayan.rover;

public record Grid(int width, int height) {

    public Grid {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Grid dimensions must be positive");
        }
    }

    public Position wrap(Position position) {
        int wrappedX = ((position.x() % width) + width) % width;
        int wrappedY = ((position.y() % height) + height) % height;
        return new Position(wrappedX, wrappedY);
    }
}
