package com.github.johantiden.adventofcode._2025;

import com.github.johantiden.adventofcode.common.Input;
import com.github.johantiden.adventofcode.common.JList;
import com.github.johantiden.adventofcode.common.Lists;
import com.github.johantiden.adventofcode.common.Matrix;

import java.util.Comparator;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;

public final class A2025_06 {
    public static String EXAMPLE = """
            123 328  51 64
             45 64  387 23
              6 98  215 314
            *   +   *   +
            """;
    static final String REAL = Input.readWholeFileAsString("/A2025_06.input.txt");

    public static long a(String input) {
        Matrix<String> split = splitInput(input);
        Matrix<String> transpose = split.transpose();
        JList<Long> calculatedRows = transpose
                .rows()
                .map(A2025_06::calculate);
        return calculatedRows
                .reduce(Long::sum);
    }

    public static long b(String input) {
        Matrix<Character> split = splitInputB(input);
        Matrix<Character> transpose = split.transpose();

        long sum = 0;
        JList<Long> numbers = JList.of();
        BinaryOperator<Long> operator = null;
        for (int y = 0; y < transpose.height(); y++) {
            JList<Character> row = transpose.getRow(y)
                    .filter(c -> c != ' ');

            if (row.isEmpty()) {
                assert operator != null;
                sum += numbers.reduce(operator);
                operator = null;
                numbers = JList.of();
            } else {
                if (row.last() == '*' || row.last() == '+') {
                    Character operatorStr = row.getLast();
                    operator = operatorStr == '*' ? (a, b) -> a * b : Long::sum;
                    row = row.minusLast();
                }

                long number = Long.parseLong(row.stream().map(String::valueOf).collect(Collectors.joining()));
                numbers = numbers.plus(number);
            }
        }
        sum += numbers.reduce(operator);
        return sum;
    }

    private static long calculate(JList<String> row) {
        String operatorStr = row.getLast();
        BinaryOperator<Long> operator = operatorStr.equals("*") ? (a, b) -> a*b :  Long::sum;
        JList<Long> numbers = row.minusLast()
                .map(Long::parseLong);

        return numbers.reduce(operator);
    }

    private static Matrix<String> splitInput(String input) {
        JList<String> rows = Input.splitRows(input);
        JList<String> trimmed = rows
                .map(row -> row.trim().replaceAll(" +", ","));
        JList<JList<String>> map = trimmed
                .map(row -> Input.split(",", row));
        return Matrix.of(map);
    }

    private static Matrix<Character> splitInputB(String input) {
        JList<JList<Character>> split = Input.splitRows(input)
                .map(Lists::charactersOf);
        long width = split.map(JList::size).max(Comparator.naturalOrder());
        split = split.map(row -> pad(row, width, ' '));
        return Matrix.of(split);
    }

    private static JList<Character> pad(JList<Character> row, long wantedSize, char c) {
        if (wantedSize > row.size()) {
            long numberOfPads = wantedSize - row.size();
            JList<Character> pads = Lists.<Character>repeat(c, Math.toIntExact(numberOfPads));
            row = row.plusAll(pads);
        }
        return row;
    }
}
