package com.github.johantiden.adventofcode._2025;

import com.github.johantiden.adventofcode.common.Input;
import com.github.johantiden.adventofcode.common.JList;
import com.github.johantiden.adventofcode.common.Lists;
import com.github.johantiden.adventofcode.common.Matrix;
import com.github.johantiden.adventofcode.common.Pair;
import com.github.johantiden.adventofcode.common.PointInt;

import java.util.function.Function;
import javax.annotation.Nonnull;

public final class A2025_04 {
    public static String EXAMPLE = """
            ..@@.@@@@.
            @@@.@.@.@@
            @@@@@.@.@@
            @.@@@@..@.
            @@.@@@@.@@
            .@@@@@@@.@
            .@.@.@.@@@
            @.@@@.@@@@
            .@@@@@@@@.
            @.@.@@@.@.
            """;
    static final String REAL = Input.readWholeFileAsString("/A2025_04.input.txt");

    enum Entity {
        EMPTY('.'),
        PAPER('@'),
        PAPER_MARKED('x'),
        ;

        private final char c;

        Entity(char c) {
            this.c = c;
        }

        public static Entity of(Character c) {
            return switch (c) {
                case '.' -> EMPTY;
                case '@' -> PAPER;
                default -> throw new IllegalArgumentException();
            };
        }

        @Override
        public String toString() {
            return ""+c;
        }
    }
    public static int a(String input) {
        Matrix<Entity> grid = parse(input);
//        System.out.println(toString(grid));

        Matrix<Entity> marked = grid.mapWithCoordinates(mark(grid));
//        System.out.println("-------------");
//        System.out.println(toString(marked));

        return marked.countIf(e -> e == Entity.PAPER_MARKED);
    }

    @Nonnull
    private static Function<Pair<PointInt, Entity>, Entity> mark(Matrix<Entity> grid) {
        return p -> {
            if (p.right() == Entity.EMPTY) {
                return Entity.EMPTY;
            }
            if (countNeighbors(p.left(), grid) < 4) {
                return Entity.PAPER_MARKED;
            } else {
                return p.right();
            }
        };
    }

    public static long b(String input) {
        Matrix<Entity> current = parse(input);
        long sum = 0;
        while(true) {
            Matrix<Entity> marked = current.mapWithCoordinates(mark(current));
//            System.out.println("-------------------------------");
//            System.out.println(toString(marked));

            int countMarked = marked.countIf(e -> e == Entity.PAPER_MARKED);
            sum += countMarked;
            current = marked.map(e -> e == Entity.PAPER_MARKED ? Entity.EMPTY : e);
//            System.out.println("-------------------------------");
//            System.out.println(toString(current));
            if (countMarked == 0) {
                return sum;
            }
        }
    }

    private static long countNeighbors(PointInt coordinate, Matrix<Entity> grid) {
        return coordinate.neighbors9()
                .filter(grid::isInside)
                .map(grid::get)
                .countIf(e -> e == Entity.PAPER) - 1;
    }

    private static Matrix<Entity> parse(String input) {
        JList<String> rows = Input.splitRows(input);
        Matrix<Entity> map = new Matrix<>(
                rows.map(A2025_04::parseRow)
        );
        return map;
    }

    private static JList<Entity> parseRow(String row) {
        return Lists.charactersOf(row)
                .map(c -> Entity.of(c));
    }
}
