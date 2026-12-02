package org.togetherjava.aoc.solutions.y2026;

import org.togetherjava.aoc.internal.puzzle.AdventDay;
import org.togetherjava.aoc.internal.puzzle.PuzzleInput;
import org.togetherjava.aoc.internal.puzzle.PuzzleSolution;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@AdventDay(day=2)
public class Day02 implements PuzzleSolution {
    @Override
    public Object part1(PuzzleInput input) {
        char[] instructions = input.toCharGrid()[0];
        int steps = 0;
        int currentPos = 0;

        String sequence = "roygbv";

        for (char c : instructions) {
            int nextPos = sequence.indexOf(c);
            if (nextPos > currentPos) {
                steps += nextPos - currentPos;
            } else {
                steps += (6 - currentPos + nextPos);
            }
            currentPos = nextPos;
        }

        return steps;
    }

    @Override
    public Object part2(PuzzleInput input) {
        Map<Character, Long> instructions = input.getLines().getFirst().chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        long steps = 0;
        char previousChar = 'r';

        String reverseSequence = "rvbgyo";

        for (char c : reverseSequence.toCharArray()) {
            if (instructions.containsKey(c)) {
                steps += 6 - reverseSequence.indexOf(c) + reverseSequence.indexOf(previousChar);
                steps += (instructions.get(c) - 1) * 6;
                previousChar = c;
            }
        }

        return steps;
    }
}