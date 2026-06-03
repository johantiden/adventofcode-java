package com.github.johantiden.adventofcode._2025;

import org.junit.jupiter.api.Test;

import java.util.concurrent.ExecutionException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class A2025_08Test {

    @Test
    void name() throws ExecutionException {
        assertEquals(40, A2025_08.a(A2025_08.EXAMPLE, 10));
        assertEquals(171503, A2025_08.a(A2025_08.REAL, 1000));

        assertEquals(25272, A2025_08.b(A2025_08.EXAMPLE));
        assertEquals(9069509600l, A2025_08.b(A2025_08.REAL)); // 16 minutes :D TODO: Optimize
    }

    @Test
    void asd() {
        // the third is closer to the second, testing recursive search for neighbors
        assertEquals(3, A2025_08.a(
                """
                162,817,812
                57,618,57
                52,470,668 
                """, 2));


    }
}