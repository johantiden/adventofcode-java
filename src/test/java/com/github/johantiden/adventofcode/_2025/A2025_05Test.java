package com.github.johantiden.adventofcode._2025;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class A2025_05Test {

    @Test
    void name() {
        assertEquals(3, A2025_05.a(A2025_05.EXAMPLE));
        assertEquals(868, A2025_05.a(A2025_05.REAL));

        assertEquals(14, A2025_05.b(A2025_05.EXAMPLE));
        assertEquals(354143734113772l, A2025_05.b(A2025_05.REAL));
    }
}