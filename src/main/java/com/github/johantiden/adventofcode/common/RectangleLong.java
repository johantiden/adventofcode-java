package com.github.johantiden.adventofcode.common;

public record RectangleLong(long left, long top, long width, long height) {
    public static final RectangleLong EMPTY = new RectangleLong(0, 0, 0, 0);

    public static RectangleLong leftRightTopBottom(long left, long right, long top, long bottom) {
        return new RectangleLong(left, top, right - left, bottom - top);
    }

    public static RectangleLong ofPoints(PointLong a, PointLong b) {
        return leftRightTopBottom(
                Math.min(a.x(), b.x()),
                Math.max(a.x(), b.x()),
                Math.min(a.y(), b.y()),
                Math.max(a.y(), b.y()));
    }

    public RectangleLong union(RectangleLong that) {
        return leftRightTopBottom(
                Math.min(left, that.left),
                Math.max(right(), that.right()),
                Math.min(top, that.top),
                Math.max(bottom(), that.bottom()));
    }

    public long bottom() {
        return top + height;
    }

    public long right() {
        return left + width;
    }

    public boolean contains(int x, int y) {
        return x >= left &&
                x <= right() &&
                y >= top &&
                y <= bottom();
    }
}
