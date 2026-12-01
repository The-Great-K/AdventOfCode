package org.togetherjava.aoc;

import org.togetherjava.aoc.internal.AocRunner;

public class AOC {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        AocRunner.run(2026, 1);
        System.out.println("Time Taken: " + (System.currentTimeMillis() - startTime));
    }
}
