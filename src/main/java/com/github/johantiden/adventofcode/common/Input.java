package com.github.johantiden.adventofcode.common;

import com.github.johantiden.adventofcode._2025.A2025_01;
import com.google.common.io.Resources;

import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import javax.annotation.Nonnull;

public class Input {


    @Nonnull
    public static JList<String> splitRows(String input) {
        return split("\n", input);
    }

    @Nonnull
    public static JList<String> split(String regex, String input) {
        return JList.of(input.split(regex));
    }

    public static JList<Integer> splitToInt(String regex, String string) {
        return split(regex, string)
                .map(Integer::parseInt);
    }

    public static JList<String> splitComma(String input) {
        return split(",", input);
    }

    public static String readWholeFileAsString(String s) {
        URL resource = A2025_01.class.getResource(s);
        try {
            return Resources.toString(resource, Charset.defaultCharset()).trim();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
