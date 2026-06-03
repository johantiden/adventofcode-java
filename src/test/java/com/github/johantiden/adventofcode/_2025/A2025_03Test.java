package com.github.johantiden.adventofcode._2025;

import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class A2025_03Test {
    @Test
    void name() {
        assertEquals(357, A2025_03.a(A2025_03.EXAMPLE));
        assertEquals(17311, A2025_03.a(A2025_03.REAL));

        assertEquals(3121910778619l, A2025_03.b(A2025_03.EXAMPLE));
        assertEquals(171419245422055l, A2025_03.b(A2025_03.REAL));
    }

    @Test
    void test12() {
        assertEquals(987654321111l, A2025_03.findMax(A2025_03.parseRow("987654321111111"), 12, new HashMap<>()));
        assertEquals(811111111119l, A2025_03.findMax(A2025_03.parseRow("811111111111119"), 12, new HashMap<>()));
        assertEquals(434234234278l, A2025_03.findMax(A2025_03.parseRow("234234234234278"), 12, new HashMap<>()));
    }

    @Test
    void testLast() {
        A2025_03.BatteryBank batteryBank = A2025_03.parseRow("811111111111119");
        assertEquals(89l, A2025_03.findMax(batteryBank, 2, new HashMap<>()));
    }
}