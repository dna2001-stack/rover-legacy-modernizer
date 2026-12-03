package com.nayan.rover;

public class MarsRover {

    private final Grid grid;
    private Position position;
    private Direction direction;

    public MarsRover(int x, int y, char dir, int maxX, int maxY) {
        this.grid = new Grid(maxX, maxY);
        this.direction = Direction.fromCode(dir);
        this.position = grid.wrap(new Position(x, y));
    }

    public void execute(String commands) {
        if (commands == null || commands.isEmpty()) {
            return;
        }
        for (int i = 0; i < commands.length(); i++) {
            apply(Command.fromCode(commands.charAt(i)));
        }
    }

    private void apply(Command command) {
        switch (command) {
            case LEFT -> direction = direction.turnLeft();
            case RIGHT -> direction = direction.turnRight();
            case MOVE -> position = grid.wrap(position.translate(direction.dx(), direction.dy()));
        }
    }

    public String report() {
        return position.x() + " " + position.y() + " " + direction.code();
    }
}
