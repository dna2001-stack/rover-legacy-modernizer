package com.nayan.rover;

public enum Command {
    LEFT('L'),
    RIGHT('R'),
    MOVE('M');

    private final char code;

    Command(char code) {
        this.code = code;
    }

    public static Command fromCode(char code) {
        for (Command command : values()) {
            if (command.code == code) {
                return command;
            }
        }
        throw new IllegalArgumentException("Unknown command: " + code);
    }
}
