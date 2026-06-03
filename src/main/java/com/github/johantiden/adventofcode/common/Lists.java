package com.github.johantiden.adventofcode.common;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import javax.annotation.Nonnull;

public class Lists {
    public static <T> Matrix<T> slidingWindows(JList<T> list, int windowSize) {
        JList<JList<T>> windows = JList.<JList<T>>of();
        for (int i = 0; i < list.size() - windowSize + 1; i++) {
            JList<T> window = JList.of();
            for (int j = 0; j < windowSize; j++) {
                window = window.plus(list.get(i + j));
            }
            windows = windows.plus(window);
        }
        return Matrix.of(windows);
    }

    public static JList<Integer> range(int startInclusive, int endExclusive) {
        return new JList<>(IntStream.range(startInclusive, endExclusive).boxed().toList());
    }

    public static JList<Integer> range(int endExclusive) {
        return new JList<>(IntStream.range(0, endExclusive).boxed().toList());
    }

    /**
     * Like a for-loop but to be used functionally
     */
    public static JList<Integer> range(int startInclusive, int endExclusive, int update) {
        List<Integer> integers = IntStream.of(1)
                .mapMulti((dummy, c) -> {
                    for (int i = startInclusive; i != endExclusive; i += update) {
                        c.accept(i);
                    }
                })
                .boxed()
                .toList();
        return new JList<>(integers);
    }

    public static JList<Long> rangeClosed(long endInclusive) {
        return new JList<>(LongStream.rangeClosed(0, endInclusive).boxed().toList());
    }

    public static JList<Long> rangeClosed(long startInclusive, long endInclusive) {
        return new JList<>(LongStream.rangeClosed(startInclusive, endInclusive).boxed().toList());
    }

    public static JList<Integer> rangeClosed(int startInclusive, int endInclusive) {
        return new JList<>(IntStream.rangeClosed(startInclusive, endInclusive).boxed().toList());
    }

    public static JList<Integer> ints(int start, UnaryOperator<Integer> next, int size) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(start);

        int number = start;
        for (int i = 0; i < size - 1; i++) {
            number = next.apply(number);
            list.add(number);
        }
        return new JList<>(list);
    }

    @Nonnull
    public static Function<JList<Integer>, Integer> sum() {
        return list -> list.reduce(0, Integer::sum);
    }

    public static JList<Character> charactersOf(String string) {
        List<Character> chars = string.chars().mapToObj(i -> (char) i).toList();
        return new JList<>(chars);
    }

    public static <T> JList<T> repeat(T t, int count) {
        ArrayList<T> list = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            list.add(t);
        }
        return new JList<>(list);
    }

    public static <T> JList<T> repeat(Supplier<T> tSupplier, int count) {
        ArrayList<T> list = new ArrayList<>(count);
        list.add(tSupplier.get());
        return new JList<>(list);
    }

    public static <L, R> JList<Pair<L, R>> zip(JList<L> left, JList<R> right) {
        if (left.size() != right.size()) {
            throw new IllegalArgumentException("zip requires both lists to be of equal length! "
                    + "left.size()=" + left.size() + ", "
                    + "right.size()=" + right.size());
        }

        ArrayList<Pair<L, R>> newInner = new ArrayList<>(left.size());

        for (int i = 0; i < left.size(); i++) {
            newInner.add(new Pair<>(left.get(i), right.get(i)));
        }

        return new JList<>(newInner);
    }

    public static <A, B> JList<Pair<A, B>> cartesianProduct(JList<A> a, JList<B> b) {
        List<Pair<A, B>> result = new ArrayList<>();

        for (int i = 0; i < a.size(); i++) {
            for (int j = 0; j < b.size(); j++) {
                result.add(new Pair<>(a.get(i), b.get(j)));
            }
        }
        return new JList<>(result);
    }

    /**
     * Like cartesian product but only produces each pair one, i.e. the symmetrical shape of the cartesian product is reduced to a triangle.
     */
    public static <A, B> JList<Pair<A, B>> triangularProduct(JList<A> a, JList<B> b, boolean includeSelfPairs) {
        List<Pair<A, B>> result = new ArrayList<>();

        for (int i = 0; i < a.size(); i++) {
            for (int j = i; j < b.size(); j++) {
                if (i != j || includeSelfPairs) {
                    result.add(new Pair<>(a.get(i), b.get(j)));
                }
            }
        }
        return new JList<>(result);
    }
}
