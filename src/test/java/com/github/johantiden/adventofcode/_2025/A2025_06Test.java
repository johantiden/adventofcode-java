package com.github.johantiden.adventofcode._2025;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class A2025_06Test {

    @Test
    void name() {
        assertEquals(4277556, A2025_06.a(A2025_06.EXAMPLE));
        assertEquals(5733696195703l, A2025_06.a(A2025_06.REAL));

        assertEquals(3263827, A2025_06.b(A2025_06.EXAMPLE));
        assertEquals(10951882745757l, A2025_06.b(A2025_06.REAL));
    }
}