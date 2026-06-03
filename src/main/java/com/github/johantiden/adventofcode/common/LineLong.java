package com.github.johantiden.adventofcode.common;

import java.util.ArrayList;
import java.util.List;

public record LineLong(PointLong start, PointLong end) {
    public RectangleLong getAreaOfInterest() {
        long left = Math.min(start.x(), end.x());
        long right = Math.max(start.x(), end.x());
        long top = Math.min(start.y(), end.y());
        long bottom = Math.max(start.y(), end.y());

        return RectangleLong.leftRightTopBottom(left, right, top, bottom);
    }

    public JList<PointLong> raster() {
        if (start.x() == end.x() || start.y() == end.y()) {
            int dx = Long.signum(end.x() - start.x());
            int dy = Long.signum(end.y() - start.y());

            List<PointLong> points = new ArrayList<>();
            long currentX = start.x();
            long currentY = start.y();

            while (currentX != end.x() || currentY != end.y()) {
                points.add(new PointLong(currentX, currentY));
                currentX += dx;
                currentY += dy;
            }
            points.add(end);

            return JList.copyOf(points);
        } else {
            throw new IllegalStateException("Only fully horizontal or vertical lines can be rasterized");
        }
    }
}
