package com.github.johantiden.adventofcode.common;

public record PointLong(long x, long y) {


    public JList<PointLong> neighbors4() {
        return JList.of(
                plus(0, 1),
                plus(1, 0),
                plus(0, -1),
                plus(-1, 0)
        );
    }

    public JList<PointLong> neighbors9() {
        return Lists.rangeClosed(-1, 1)
                .flatMap(yy ->
                        Lists.rangeClosed(-1, 1).map(xx -> plus(xx, yy)));
    }

    public PointLong plus(long x, long y) {
        return new PointLong(this.x+x, this.y+y);
    }

    public PointLong down() {
        return new PointLong(this.x, this.y + 1);
    }

    public PointLong left() {
        return new PointLong(this.x - 1, this.y);
    }

    public PointLong right() {
        return new PointLong(this.x + 1, this.y);
    }
}
