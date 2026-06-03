package com.github.johantiden.adventofcode._2025;

import org.junit.jupiter.api.Test;

import static com.github.johantiden.adventofcode._2025.A2025_02.EXAMPLE;
import static com.github.johantiden.adventofcode._2025.A2025_02.REAL;
import static org.junit.jupiter.api.Assertions.*;

class A2025_02Test {
    @Test
    void name() {
        assertEquals(1227775554, A2025_02.a(EXAMPLE));
        assertEquals(23534117921l, A2025_02.a(REAL));

        assertEquals(4174379265l, A2025_02.b(EXAMPLE));
        assertEquals(31755323497l, A2025_02.b(REAL));
    }
}
