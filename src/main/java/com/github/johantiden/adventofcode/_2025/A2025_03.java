package com.github.johantiden.adventofcode._2025;

import com.github.johantiden.adventofcode.common.Input;
import com.github.johantiden.adventofcode.common.JList;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import static com.github.johantiden.adventofcode.common.Lists.charactersOf;

public final class A2025_03 {
    public static String EXAMPLE = """
            987654321111111
            811111111111119
            234234234234278
            818181911112111
            """;
    static final String REAL = Input.readWholeFileAsString("/A2025_03.input.txt");

    record BatteryBank(JList<Integer> batteries) {
        public Long sumEnabled(int[] indices) {
            if (indices == null) {
                return 0L;
            }
            long sum =  0;
            for (int i = 0; i < indices.length; i++) {
                sum *= 10;
                sum += batteries.get(indices[i]);
            }
            return sum;
        }

        @Override
        public String toString() {
            return batteries.map(String::valueOf).stream().collect(Collectors.joining());
        }

        public BatteryBank subString(int i) {
            return new BatteryBank(batteries.subString(i));
        }
    }

    public static long a(String input) {
        return solve(input, 2);
    }

    public static long b(String input) {
        return solve(input, 12);
    }

    private static long solve(String input, int numberOfEnabled) {
        record BatteryBankAndIndices(BatteryBank batteryBank, long best) {}
        JList<BatteryBank> banks = parse(input);
        return banks
                .stream()
                .parallel()
                .map((BatteryBank batteryBank) -> {
                    long best = findMax(batteryBank, numberOfEnabled, new HashMap<>());
                    System.out.println("Found max for " + batteryBank + ":" + best);
                    return new BatteryBankAndIndices(batteryBank, best);
                })
                .map(batteryBankAndIndices -> batteryBankAndIndices.best)
                .mapToLong(i -> i)
                .sum();
    }

    record CacheKey(BatteryBank bank, int length) {}
    static long findMax(BatteryBank batteryBank, int length, Map<CacheKey, Long> cache) {
        if (length == 1) {
            return batteryBank.batteries.max(Comparator.naturalOrder());
        }
        CacheKey cacheKey = new CacheKey(batteryBank, length);
        if (cache.containsKey(cacheKey)) {
            return cache.get(cacheKey);
        }
        long bestSum = 0;
        int maxIndex = batteryBank.batteries.size() - (length);
        for (int i = 0; i <= maxIndex; i++) {
            BatteryBank suffix = batteryBank.subString(i+1);
            Integer thisNumber = batteryBank.batteries.get(i);
            long childMax = findMax(suffix, length-1, cache);
            long thisNumberValue = (long) (Math.pow(10, length-1) * thisNumber);
            long res = thisNumberValue +childMax;
            if (res > bestSum) {
                bestSum = res;
            }
        }
        cache.put(cacheKey, bestSum);
        return bestSum;
    }

    private static JList<BatteryBank> parse(String input) {
        return JList.copyOf(Input.splitRows(input).stream()
                .map(A2025_03::parseRow)
                .toList());
    }

    static BatteryBank parseRow(String row) {
        JList<Character> characters = charactersOf(row);
        JList<Integer> list = JList.copyOf(characters.stream()
                .map(c -> Integer.parseInt("" + c))
                .toList());
        return new BatteryBank(list);
    }
}
