package org.togetherjava.aoc;

import org.togetherjava.aoc.internal.AocRunner;

public class AOC {
    static void main() {
        long startTime = System.currentTimeMillis();
        AocRunner.run(2026, 4);
        System.out.println("Time Taken: " + (System.currentTimeMillis() - startTime));
    }
}
