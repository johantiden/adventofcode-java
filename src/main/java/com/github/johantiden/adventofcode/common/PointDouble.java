package com.github.johantiden.adventofcode.common;

public record PointDouble(double x, double y) {


    public JList<PointDouble> neighbors4() {
        return JList.of(
                plus(0, 1),
                plus(1, 0),
                plus(0, -1),
                plus(-1, 0)
        );
    }

    public JList<PointDouble> neighbors9() {
        return Lists.rangeClosed(-1, 1)
                .flatMap(yy ->
                        Lists.rangeClosed(-1, 1).map(xx -> plus(xx, yy)));
    }

    public PointDouble plus(int x, int y) {
        return new PointDouble(this.x+x, this.y+y);
    }

    public PointDouble down() {
        return new PointDouble(this.x, this.y + 1);
    }

    public PointDouble left() {
        return new PointDouble(this.x - 1, this.y);
    }

    public PointDouble right() {
        return new PointDouble(this.x + 1, this.y);
    }
}
