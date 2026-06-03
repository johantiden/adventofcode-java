package com.github.johantiden.adventofcode.common;

public record Range(long min, long max) {
    public boolean contains(long id) {
        return id >= min && id <= max;
    }

    public boolean intersects(Range b) {
        return intersects(this, b);
    }

    public static boolean intersects(Range a, Range b) {
        return a.max >= b.min && a.min <= b.max;
    }

    public Range merge(Range range) {
        return new Range(
                Math.min(min, range.min),
                Math.max(max, range.max)
        );
    }

    public long size() {
        return max - min + 1; // 6-8 -> 6,7,8 -> 3
    }
}
