package com.github.johantiden.adventofcode.common;

import java.util.ArrayList;
import java.util.List;

public record PolygonLong(JList<PointLong> points) {

    public int size() {
        return points.size();
    }

    public PointLong get(int index) {
        return points.get(index);
    }

    public boolean isInside(PointLong point) {
        return isInside(point.x(), point.y());
    }

    public boolean isInside(long x, long y) {
        int j = size() - 1;
        boolean oddNodes = false;

        for (int i = 0; i < size(); i++) {
            if ((get(i).y() < y && get(j).y() >= y || get(j).y() < y && get(i).y() >= y) &&
                    get(i).x() + (y - get(i).y()) / (get(j).y() - get(i).y()) * (get(j).x() - get(i).x()) < x) {
                oddNodes = !oddNodes;
            }
            j = i;
        }

        return oddNodes;
    }

    public JList<PointLong> getPerimeter() {
        JList<PointLong> nodes = points.plus(points.getFirst());
        List<LineLong> lines = new ArrayList<>();
        for (int i = 0; i < nodes.size() - 1; i++) {
            lines.add(new LineLong(nodes.get(i), nodes.get(i + 1)));
        }
        return JList.copyOf(lines.stream()
                .flatMap(line -> line.raster().stream())
                .toList());
    }
}
