package com.github.johantiden.adventofcode.common;

import com.github.johantiden.adventofcode._2025.A2025_09;
import com.google.common.cache.CacheBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PolygonLongTest {

    @Test
    void name() {
        PolygonLong polygonBox = new PolygonLong(JList.of(
                new PointLong(0, 0),
                new PointLong(2, 0),
                new PointLong(2, 2),
                new PointLong(0, 2)
        ));

        RectangleLong rect = new RectangleLong(0, 0, 2, 2);

        boolean fullyInside = A2025_09.isFullyInside(CacheBuilder.newBuilder().build(), rect, polygonBox);
        assertEquals(true, fullyInside);
    }
}