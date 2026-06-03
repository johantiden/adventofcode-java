package com.github.johantiden.adventofcode.common;

public record Point3dLong(long x, long y, long z) {

    public static double distance(Point3dLong left, Point3dLong right) {
        long dx = right.x - left.x;
        long dy = right.y - left.y;
        long dz = right.z - left.z;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }
}
