package com.github.johantiden.adventofcode._2025;

import com.github.johantiden.adventofcode.common.PointLong;
import org.junit.jupiter.api.Test;

import static com.github.johantiden.adventofcode._2025.A2025_09.rectangleArea;
import static org.junit.jupiter.api.Assertions.assertEquals;

class A2025_09Test {

    @Test
    void name() {
        assertEquals(50, A2025_09.a(A2025_09.EXAMPLE));
        assertEquals(4764078684l, A2025_09.a(A2025_09.REAL));

        assertEquals(24, A2025_09.b(A2025_09.EXAMPLE));
        assertEquals(9069509600l, A2025_09.b(A2025_09.REAL));
    }

    @Test
    void testAreasFromExamples() {
        assertEquals(24, rectangleArea(new PointLong(2,5), new PointLong(9,7)));
        assertEquals(35, rectangleArea(new PointLong(7,1), new PointLong(11,7)));
        assertEquals(6, rectangleArea(new PointLong(7,3), new PointLong(2,3)));
        assertEquals(50, rectangleArea(new PointLong(2,5), new PointLong(11,1)));
    }
}