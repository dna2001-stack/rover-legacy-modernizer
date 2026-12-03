package com.nayan.rover;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MarsRoverCharacterizationTest {

    @Test
    void rejectsInvalidGridDimensionsAndDirection() {
        assertThrows(IllegalArgumentException.class, () -> new MarsRover(0, 0, 'N', 0, 5));
        assertThrows(IllegalArgumentException.class, () -> new MarsRover(0, 0, 'N', 5, -1));
        assertThrows(IllegalArgumentException.class, () -> new MarsRover(0, 0, 'X', 5, 5));
    }

    @Test
    void normalizesInitialCoordinatesWithinGridBounds() {
        MarsRover rover = new MarsRover(-1, 5, 'N', 5, 5);
        assertEquals("4 0 N", rover.report());
    }

    @Test
    void ignoresNullAndEmptyCommandStrings() {
        MarsRover rover = new MarsRover(1, 2, 'N', 5, 5);
        rover.execute(null);
        rover.execute("");
        assertEquals("1 2 N", rover.report());
    }

    @Test
    void rotatesLeftThroughAllFourDirections() {
        MarsRover rover = new MarsRover(0, 0, 'N', 5, 5);
        rover.execute("L");
        assertEquals("0 0 W", rover.report());
        rover.execute("L");
        assertEquals("0 0 S", rover.report());
        rover.execute("L");
        assertEquals("0 0 E", rover.report());
        rover.execute("L");
        assertEquals("0 0 N", rover.report());
    }

    @Test
    void rotatesRightThroughAllFourDirections() {
        MarsRover rover = new MarsRover(0, 0, 'N', 5, 5);
        rover.execute("R");
        assertEquals("0 0 E", rover.report());
        rover.execute("R");
        assertEquals("0 0 S", rover.report());
        rover.execute("R");
        assertEquals("0 0 W", rover.report());
        rover.execute("R");
        assertEquals("0 0 N", rover.report());
    }

    @Test
    void movesOneStepInEachCardinalDirection() {
        MarsRover north = new MarsRover(2, 2, 'N', 5, 5);
        north.execute("M");
        assertEquals("2 3 N", north.report());

        MarsRover east = new MarsRover(2, 2, 'E', 5, 5);
        east.execute("M");
        assertEquals("3 2 E", east.report());

        MarsRover south = new MarsRover(2, 2, 'S', 5, 5);
        south.execute("M");
        assertEquals("2 1 S", south.report());

        MarsRover west = new MarsRover(2, 2, 'W', 5, 5);
        west.execute("M");
        assertEquals("1 2 W", west.report());
    }

    @Test
    void wrapsAroundAllFourGridEdges() {
        MarsRover northEdge = new MarsRover(2, 4, 'N', 5, 5);
        northEdge.execute("M");
        assertEquals("2 0 N", northEdge.report());

        MarsRover eastEdge = new MarsRover(4, 2, 'E', 5, 5);
        eastEdge.execute("M");
        assertEquals("0 2 E", eastEdge.report());

        MarsRover southEdge = new MarsRover(2, 0, 'S', 5, 5);
        southEdge.execute("M");
        assertEquals("2 4 S", southEdge.report());

        MarsRover westEdge = new MarsRover(0, 2, 'W', 5, 5);
        westEdge.execute("M");
        assertEquals("4 2 W", westEdge.report());
    }

    @Test
    void executesMultiStepNavigationSequences() {
        MarsRover first = new MarsRover(1, 2, 'N', 5, 5);
        first.execute("LMLMLMLMM");
        assertEquals("1 3 N", first.report());

        MarsRover second = new MarsRover(3, 3, 'E', 6, 6);
        second.execute("MMRMMRMRRM");
        assertEquals("5 1 E", second.report());
    }

    @Test
    void throwsExceptionOnUnknownCommand() {
        MarsRover rover = new MarsRover(1, 1, 'N', 5, 5);
        assertThrows(IllegalArgumentException.class, () -> rover.execute("MX"));
    }
}
