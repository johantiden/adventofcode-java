package com.github.johantiden.adventofcode._2025;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class A2025_04Test {
    @Test
    void name() {
        assertEquals(13, A2025_04.a(A2025_04.EXAMPLE));
        assertEquals(1363, A2025_04.a(A2025_04.REAL));

        assertEquals(43, A2025_04.b(A2025_04.EXAMPLE));
        assertEquals(8184, A2025_04.b(A2025_04.REAL));
    }
}