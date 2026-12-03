package com.nayan.rover;

public class MarsRover {

    private int x;
    private int y;
    private char dir;
    private final int maxX;
    private final int maxY;

    public MarsRover(int x, int y, char dir, int maxX, int maxY) {
        if (maxX <= 0 || maxY <= 0) {
            throw new IllegalArgumentException("Grid dimensions must be positive");
        }
        if (dir != 'N' && dir != 'E' && dir != 'S' && dir != 'W') {
            throw new IllegalArgumentException("Invalid direction: " + dir);
        }
        this.x = ((x % maxX) + maxX) % maxX;
        this.y = ((y % maxY) + maxY) % maxY;
        this.dir = dir;
        this.maxX = maxX;
        this.maxY = maxY;
    }

    public void execute(String commands) {
        if (commands == null || commands.isEmpty()) {
            return;
        }
        for (int i = 0; i < commands.length(); i++) {
            char c = commands.charAt(i);
            if (c == 'L') {
                if (dir == 'N') {
                    dir = 'W';
                } else if (dir == 'W') {
                    dir = 'S';
                } else if (dir == 'S') {
                    dir = 'E';
                } else if (dir == 'E') {
                    dir = 'N';
                }
            } else if (c == 'R') {
                if (dir == 'N') {
                    dir = 'E';
                } else if (dir == 'E') {
                    dir = 'S';
                } else if (dir == 'S') {
                    dir = 'W';
                } else if (dir == 'W') {
                    dir = 'N';
                }
            } else if (c == 'M') {
                if (dir == 'N') {
                    y = (y + 1) % maxY;
                } else if (dir == 'E') {
                    x = (x + 1) % maxX;
                } else if (dir == 'S') {
                    y = (y - 1 + maxY) % maxY;
                } else if (dir == 'W') {
                    x = (x - 1 + maxX) % maxX;
                }
            } else {
                throw new IllegalArgumentException("Unknown command: " + c);
            }
        }
    }

    public String report() {
        return x + " " + y + " " + dir;
    }
}
