package com.github.johantiden.adventofcode.common;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RangeTest {
    @Test
    void testIntersects() {
        assertIntersectsTrueSymmetrical(new Range(0, 1), new Range(1, 2)); // Touching, not overlapping
        assertIntersectsTrueSymmetrical(new Range(0, 2), new Range(1, 2)); // Same max
        assertIntersectsTrueSymmetrical(new Range(0, 2), new Range(1, 3)); // Some overlap
        assertIntersectsTrueSymmetrical(new Range(1, 2), new Range(0, 3)); // Fully inside

        assertIntersectsFalseSymmetrical(new Range(0, 1), new Range(2, 3)); // No overlap - false
    }

    private static void assertIntersectsTrueSymmetrical(Range a, Range b) {
        assertEquals(true, Range.intersects(a, b));
        assertEquals(true, Range.intersects(b, a));
    }

    private static void assertIntersectsFalseSymmetrical(Range a, Range b) {
        assertEquals(false, Range.intersects(a, b));
        assertEquals(false, Range.intersects(b, a));
    }

    @Test
    void testSize() {
        assertEquals(1, new Range(99300079175333l, 99300079175333l).size());
        assertEquals(3, new Range(6, 8).size());
    }
}