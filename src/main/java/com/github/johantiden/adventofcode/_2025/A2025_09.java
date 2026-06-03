package com.github.johantiden.adventofcode._2025;

import com.github.johantiden.adventofcode.common.Input;
import com.github.johantiden.adventofcode.common.JList;
import com.github.johantiden.adventofcode.common.Lists;
import com.github.johantiden.adventofcode.common.Pair;
import com.github.johantiden.adventofcode.common.PointLong;
import com.github.johantiden.adventofcode.common.PolygonLong;
import com.github.johantiden.adventofcode.common.RectangleLong;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;

import java.util.Comparator;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;

public final class A2025_09 {
    public static String EXAMPLE = """
            7,1
            11,1
            11,7
            9,7
            9,5
            2,5
            2,3
            7,3
            """;
    static final String REAL = Input.readWholeFileAsString("/A2025_09.input.txt");


    public static long a(String input) {
        JList<PointLong> points = Input.splitRows(input)
                .map(Input::splitComma)
                .map(l -> l.map(Long::parseLong))
                .map(l -> new PointLong(l.getFirst(), l.getLast()));

        JList<Pair<PointLong, PointLong>> allPairs = Lists.triangularProduct(points, points, false);
        return allPairs
                .map(pair -> rectangleArea(pair.left(), pair.right()))
                .max(Comparator.naturalOrder());
    }

    static long rectangleArea(PointLong a, PointLong b) {
        long dx = Math.abs(a.x() - b.x()) + 1;
        long dy = Math.abs(a.y() - b.y()) + 1;
        return dx * dy;
    }

    public static long b(String input) {
        JList<PointLong> points = Input.splitRows(input)
                .map(Input::splitComma)
                .map(l -> l.map(Long::parseLong))
                .map(l -> new PointLong(l.getFirst(), l.getLast()));

        JList<Pair<PointLong, PointLong>> allPairs = Lists.triangularProduct(points, points, false);
        allPairs = allPairs
                .sorted(Comparator.<Pair<PointLong, PointLong>, Long>comparing(pair -> rectangleArea(pair.left(), pair.right())).reversed());

        PolygonLong polygon = new PolygonLong(points);
        Cache<PointLong, Boolean> cache = CacheBuilder.newBuilder()
                .maximumSize(10_000)
                .build();

        for (Pair<PointLong, PointLong> rect : allPairs.iterable()) {
            if (isFullyInside(cache, RectangleLong.ofPoints(rect.left(), rect.right()), polygon)) {
                return rectangleArea(rect.left(), rect.right());
            }
        }
        return -1;
    }

    public static boolean isFullyInside(Cache<PointLong, Boolean> cache, RectangleLong rect, PolygonLong polygon) {
        JList<PointLong> perimeter = polygon.getPerimeter();
        for (PointLong point : raster(rect)) {
            try {
                Boolean inside = cache.get(point, () -> polygon.points().contains(point) || polygon.isInside(point) || perimeter.contains(point));
                if (!inside) {
                    return false;
                }
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        }
        return true;
    }

    public static Iterable<PointLong> raster(RectangleLong r) {
        return () -> new Iterator<PointLong>() {
            private int _y = 0;
            private int _x = 0;

            @Override
            public boolean hasNext() {
                return _y <= r.height();
            }

            @Override
            public PointLong next() {
                PointLong point = new PointLong(r.left() + _x, r.top() + _y);
                _x++;
                if (_x > r.width()) {
                    _x = 0;
                    _y++;
                }
                return point;
            }
        };
    }
}
