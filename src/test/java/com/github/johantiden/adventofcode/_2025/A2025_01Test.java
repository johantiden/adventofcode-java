package com.github.johantiden.adventofcode._2025;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class A2025_01Test {
    @Test
    void name() {
        assertEquals(3, A2025_01.a(A2025_01.EXAMPLE));
        assertEquals(984, A2025_01.a(A2025_01.REAL));


        assertEquals(6, A2025_01.b(A2025_01.EXAMPLE));
        assertEquals(5657, A2025_01.b(A2025_01.REAL));
    }

    @Test
    void testR1000b() {
        assertEquals(10, A2025_01.turn(50, "R1000").countZeroes());
    }

    @Test
    void testBCountsStopsAtZero() {
        assertEquals(2, A2025_01.b(
                """
                L50
                R50
                L50
                L1
                """
        ));
        assertEquals(0, A2025_01.turn(0, "R1").countZeroes());
        assertEquals(1, A2025_01.turn(0, "R1").newDial());

        assertEquals(1, A2025_01.turn(0, "R150").countZeroes());
        assertEquals(50, A2025_01.turn(0, "R150").newDial());
    }

    @Test
    void testNeg() {
        assertEquals(95, A2025_01.turn(5, "L10").newDial());
        assertEquals(0, A2025_01.turn(95, "R5").newDial());

    }

    @Test
    void testPos() {
        assertEquals(5, A2025_01.turn(95, "R10").newDial());
        assertEquals(0, A2025_01.turn(5, "L5").newDial());

    }

    @Test
    void testSilly() {
        assertEquals(50, A2025_01.turn(50, "R500").newDial());
        assertEquals(50, A2025_01.turn(50, "L500").newDial());
    }
}