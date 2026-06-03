package com.github.johantiden.adventofcode._2025;

import com.github.johantiden.adventofcode.common.Input;

public class A2025_01 {

    static final String EXAMPLE = """
            L68
            L30
            R48
            L5
            R60
            L55
            L1
            L99
            R14
            L82
            """;
    static final String REAL = Input.readWholeFileAsString("/A2025_01.input.txt");


    public static int a(String input) {
        Dial dial = new Dial();
        int countZeroes = 0;

        String[] rows = input.split("\n");
        for (String row : rows) {
            dial.rotate(parse(row));
            if (dial.dial == 0) {
                countZeroes++;
            }
        }
        return countZeroes;
    }

    // 0x434C49434B
    public static int b(String input) {
        Dial dial = new Dial();
        String[] rows = input.split("\n");
        for (String row : rows) {
            dial.rotate(parse(row));
        }
        return dial.countZeroes;
    }

    private static class Dial{
        private int dial = 50;
        private int countZeroes = 0;

        public void rotate(Command command) {
            if (command.left) {
                stepLeft(command.num);
            } else {
                stepRight(command.num);
            }
        }

        private void stepLeft(int steps) {
            if (steps > 0) {
                dial--;
                if (dial == 0) {
                    countZeroes++;
                }
                if (dial < 0) {
                    dial += 100;
                }
                stepLeft(steps - 1);
            }
        }

        private void stepRight(int steps) {
            if (steps > 0) {
                dial++;
                if (dial > 99) {
                    dial = 0;
                    countZeroes++;
                }
                stepRight(steps - 1);
            }

        }

    }

    record TurnResult(int newDial, int countZeroes) {
    }

    record Command(boolean left, int num) {

    }

    public static Command parse(String row) {
        boolean left = false;
        if (!row.isEmpty() && row.charAt(0) == 'L') {
            left = true;
        }
        int num = Integer.parseInt(row.substring(1));
        return new Command(left, num);
    }

    public static TurnResult turn(int dial, String command) {
        boolean left = false;
        if (!command.isEmpty() && command.charAt(0) == 'L') {
            left = true;
        }
        int num = Integer.parseInt(command.substring(1));
        return turn(dial, left, num);
    }

    public static TurnResult turn(int dial, boolean left, int steps) {
        boolean didFlip = false;
        int countZeroes = 0;
        if (left && dial == 0) {
            countZeroes--;
        }
        int parity = left ? -1 : 1;
        dial += parity * steps;
        while (dial < 0) {
            didFlip = true;
            countZeroes++;
            dial += 100;
        }
        while (dial > 99) {
            didFlip = true;
            countZeroes++;
            dial -= 100;
        }
        if (dial == 0 && !didFlip) {
            countZeroes++;
        }
        return new TurnResult(dial, countZeroes);
    }
}
