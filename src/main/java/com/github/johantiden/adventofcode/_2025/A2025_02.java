package com.github.johantiden.adventofcode._2025;

import com.github.johantiden.adventofcode.common.Input;
import com.github.johantiden.adventofcode.common.JList;
import com.github.johantiden.adventofcode.common.Lists;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class A2025_02 {
    public static String EXAMPLE = "11-22,95-115,998-1012,1188511880-1188511890,222220-222224,1698522-1698528,446443-446449,38593856-38593862,565653-565659,824824821-824824827,2121212118-2121212124";
    static final String REAL = Input.readWholeFileAsString("/A2025_02.input.txt");

    public static long a(String input) {
        return solve(input, true);
    }

    public static long b(String input) {
        return solve(input, false);
    }

    private static long solve(String input, boolean onlyTwoChunks) {
        List<JList<Long>> ranges = parse(input);

        List<Long> allInvalids = new ArrayList<>();
        for (JList<Long> range : ranges) {
            List<Long> invalids = range.stream()
                    .filter(i -> isInvalid(i, onlyTwoChunks))
                    .toList();
            allInvalids.addAll(invalids);
        }
        return allInvalids.stream()
                .mapToLong(i -> i)
                .sum();
    }

    private static boolean isInvalid(long i, boolean onlyTwoChunks) {
        String str = String.valueOf(i);

        for (int numChars = 1; numChars <= str.length()/2; numChars++) {
            int numRepeats = str.length() / numChars;
            if (str.length() % numChars == 0 && (!onlyTwoChunks || numRepeats == 2)) {
                // We can evenly split the string
                String substring = str.substring(0, numChars );
                String repeated = Lists.repeat(substring, numRepeats).stream().collect(Collectors.joining());
                if (repeated.equals(str)) {
//                    System.out.println(str + " is just " + substring + " repeated.");
                    return true;
                }
            }
        }
        return false;
    }

    private static List<JList<Long>> parse(String input) {
        String[] ranges = input.split(",");
        return Arrays.stream(ranges)
                .map(A2025_02::parseRange)
                .toList();
    }

    private static JList<Long> parseRange(String rangeString) {
        String[] split = rangeString.split("-");
        return Lists.rangeClosed(
                Long.parseLong(split[0]),
                Long.parseLong(split[1])
        );
    }
}
