package com.github.johantiden.adventofcode.common;

import java.util.function.Function;

public record Pair<L, R>(L left, R right) {
    public static <L, R> Pair<L, R> of(L l, R r) {
        return new Pair<>(l, r);
    }

    public <A, B> Pair<A, B> map(Function<L, A> lMap, Function<R, B> rMap) {
        return new Pair<>(
                lMap.apply(left),
                rMap.apply(right)
        );
    }

    @Override
    public String toString() {
        return "(" + left + ", " + right + ")";
    }

}
