package com.github.johantiden.adventofcode._2025;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Idas {
    @Test
    void testkod() {
        assertEquals(1, funktion(1));
        assertEquals(4, funktion(2));
        assertEquals(9, funktion(3));
        assertEquals(16, funktion(4));
        assertEquals(25, funktion(5));
        assertEquals(36, funktion(6));
        assertEquals(1000000, funktion(1000));
    }

    private long funktion(long a) {

        // 1            = 1*1
        // 2+2          = 2*2
        // 3+3+3        = 3*3
        // 4+4+4+4      = 4*4
        // 5+5+5+5+5    = 5*5
        // 6+6+6+6+6+6  = 6*6


        // 1000+1000+1000+1000+1000+1000+1000+1000+1000 .....   =  1000*1000
        return 36;

    }
}
