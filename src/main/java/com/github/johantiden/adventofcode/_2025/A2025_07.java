package com.github.johantiden.adventofcode._2025;

import com.github.johantiden.adventofcode.common.Input;
import com.github.johantiden.adventofcode.common.JList;
import com.github.johantiden.adventofcode.common.Lists;
import com.github.johantiden.adventofcode.common.Matrix;
import com.github.johantiden.adventofcode.common.PointInt;
import com.github.johantiden.adventofcode.common.PointInt;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.concurrent.ExecutionException;
import java.util.function.Function;
import javax.annotation.Nonnull;

public final class A2025_07 {
    public static String EXAMPLE = """
            .......S.......
            ...............
            .......^.......
            ...............
            ......^.^......
            ...............
            .....^.^.^.....
            ...............
            ....^.^...^....
            ...............
            ...^.^...^.^...
            ...............
            ..^...^.....^..
            ...............
            .^.^.^.^.^...^.
            ...............
            """;
    static final String REAL = Input.readWholeFileAsString("/A2025_07.input.txt");

    public static long a(String input) {
        Matrix<Character> map = splitInput(input);
//        System.out.println(map.toStringDense());
        while (true) {
            Matrix<Character> nextMap = iterate(map);
            if (nextMap.equals(map)) {
                return countSplits(map);
            }
            map = nextMap;
//            System.out.println();
//            System.out.println(map.toStringDense());
        }
    }

    public static long b(String input) throws ExecutionException {
        Matrix<Character> map = splitInput(input);
//        System.out.println(map.toStringDense());
        int x = map.rows().getFirst().indexOf('S');

        PointInt position = new PointInt(x, 0);
        return countSubTrees(map, position, CacheBuilder.newBuilder().build());
    }

    private static long countSubTrees(Matrix<Character> map, PointInt position, Cache<PointInt, Long> cache) throws ExecutionException {
        position = goDownToNextFork(map, position);
        if (position == null) {
            // Oops we hit the bottom. Count 1 completed universe
            return 1;
        } else {
            PointInt finalPosition = position;
            return cache.get(position, () -> countSubTrees(map, finalPosition.left(), cache) +
                    countSubTrees(map, finalPosition.right(), cache));
        }
    }

    private static @Nullable PointInt goDownToNextFork(Matrix<Character> map, PointInt position) {
        position = position.down();
        if (!map.isInside(position)) {
            return null;
        } else {
            if (map.get(position) == '.') {
                return goDownToNextFork(map, position);
            } else {
                return position;
            }
        }
    }

    private static long countSplits(Matrix<Character> map) {
        return map.slidingWindows(1, 2, ' ')
                .countIf(window -> window.get(0, 0) == '|' && window.get(0, 1) == '^');
    }

    private static final JList<Function<Matrix<Character>, Matrix<Character>>> RULES = JList.of(
            beamDownFromSIfEmpty(),
            beamDownFromBeamIfEmpty(),
            splitLeft(),
            splitRight()
    );

    private static Function<Matrix<Character>, Matrix<Character>> beamDownFromSIfEmpty() {
        return writeBottom('S', '|');
    }
    private static Function<Matrix<Character>, Matrix<Character>> beamDownFromBeamIfEmpty() {
        return writeBottom('|', '|');
    }

    @Nonnull
    private static Function<Matrix<Character>, Matrix<Character>> writeBottom(char topMatcher, char bottomResult) {
        return matrix -> {
            for (int y = 0; y < matrix.height(); y++) {
                for (int x = 0; x < matrix.width(); x++) {
                    if (matrix.getOrDefault(x, y, ' ') == topMatcher) {
                        if (matrix.getOrDefault(x, y + 1, ' ') == '.') {
                            return matrix.with(x, y + 1, bottomResult);
                        }
                    }
                }
            }
            return matrix;
        };
    }

    @Nonnull
    private static Function<Matrix<Character>, Matrix<Character>> splitLeft() {
        return matrix -> {
            for (int y = 0; y < matrix.height(); y++) {
                for (int x = 0; x < matrix.width(); x++) {
                    if (matrix.getOrDefault(x+1, y, ' ') == '|') {
                        if (matrix.getOrDefault(x+1, y + 1, ' ') == '^') {
                            if (matrix.getOrDefault(x, y + 1, ' ') == '.') {
                                return matrix.with(x, y + 1, '|');
                            }
                        }
                    }
                }
            }
            return matrix;
        };
    }

    @Nonnull
    private static Function<Matrix<Character>, Matrix<Character>> splitRight() {
        return matrix -> {
            for (int y = 0; y < matrix.height(); y++) {
                for (int x = 0; x < matrix.width(); x++) {
                    if (matrix.getOrDefault(x, y, ' ') == '|') {
                        if (matrix.getOrDefault(x, y + 1, ' ') == '^') {
                            if (matrix.getOrDefault(x + 1, y + 1, ' ') == '.') {
                                return matrix.with(x + 1, y + 1, '|');
                            }
                        }
                    }
                }
            }
            return matrix;
        };
    }

    private static Matrix<Character> iterate(Matrix<Character> map) {
        for (int i = 0; i < RULES.size(); i++) {
            Function<Matrix<Character>, Matrix<Character>> rule = RULES.get(i);
            Matrix<Character> nextMap = rule.apply(map);
            if (!nextMap.equals(map)) {
                return nextMap;
            }
        }
        return map;
    }


    private static Matrix<Character> splitInput(String input) {
        JList<String> rows = Input.splitRows(input);
        JList<JList<Character>> map = rows
                .map(Lists::charactersOf);
        return Matrix.of(map);
    }

}
