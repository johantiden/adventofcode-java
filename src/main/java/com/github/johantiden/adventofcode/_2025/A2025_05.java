package com.github.johantiden.adventofcode._2025;

import com.github.johantiden.adventofcode.common.Input;
import com.github.johantiden.adventofcode.common.JList;
import com.github.johantiden.adventofcode.common.Range;

public final class A2025_05 {
    public static String EXAMPLE = """
            3-5
            10-14
            16-20
            12-18
  
            1
            5
            8
            11
            17
            32
            """;
    static final String REAL = Input.readWholeFileAsString("/A2025_05.input.txt");

    public static int a(String input) {
        JList<String> split = Input.split("\n\n", input);
        JList<Range> freshIdRanges = parseRanges(split.get(0));
        JList<Long> availableIngredientsIds = Input.splitRows(split.get(1))
                .map(Long::parseLong);

        JList<Long> fresh = availableIngredientsIds.filter(id -> freshIdRanges.anyMatch(range -> range.contains(id)));

        return fresh.size();
    }

    public static long b(String input) {
        JList<String> split = Input.split("\n\n", input);
        JList<Range> allRanges = parseRanges(split.get(0));
        JList<Range> mergedRanges = mergeOverlapping(allRanges);

        long sum = mergedRanges
                .map(Range::size)
                .reduce(Long::sum);
        return sum;
    }

    private static JList<Range> mergeOverlapping(JList<Range> allRanges) {
        for (int i = 0; i < allRanges.size(); i++) {
            for (int j = 0; j < allRanges.size(); j++) {
                if (i != j) {
                    Range a = allRanges.get(i);
                    Range b = allRanges.get(j);
                    if (a.intersects(b)) {
                        Range c = a.merge(b);
                        JList<Range> mergedRanges = allRanges
                                .minusAll(JList.of(a, b))
                                .plus(c);
                        // Nice we could merge two ranges, now try again!
                        return mergeOverlapping(mergedRanges);
                    }
                }
            }
        }
        return allRanges; // Nothing to merge
    }

    private static JList<Range> parseRanges(String inputRanges) {
        JList<Range> map = Input.splitRows(inputRanges).map(row -> {
            JList<String> split = Input.split("-", row);
            long min = Long.parseLong(split.get(0));
            long max = Long.parseLong(split.get(1));
            return new Range(min, max);
        });
        return map;
    }
}
