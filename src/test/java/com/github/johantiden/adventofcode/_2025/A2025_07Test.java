package com.github.johantiden.adventofcode._2025;

import org.junit.jupiter.api.Test;

import java.util.concurrent.ExecutionException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class A2025_07Test {

    @Test
    void name() throws ExecutionException {
        assertEquals(21, A2025_07.a(A2025_07.EXAMPLE));
        assertEquals(1711, A2025_07.a(A2025_07.REAL));

        assertEquals(40, A2025_07.b(A2025_07.EXAMPLE));
        assertEquals(36706966158365l, A2025_07.b(A2025_07.REAL));
    }
}