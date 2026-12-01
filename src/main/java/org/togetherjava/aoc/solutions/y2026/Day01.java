package org.togetherjava.aoc.solutions.y2026;

import org.togetherjava.aoc.internal.puzzle.AdventDay;
import org.togetherjava.aoc.internal.puzzle.PuzzleInput;
import org.togetherjava.aoc.internal.puzzle.PuzzleSolution;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@AdventDay(day=1)
public class Day01 implements PuzzleSolution {
    @Override
    public Object part1(PuzzleInput input) {
        Map<Integer, Integer> frequency = new HashMap<>();
        input.getLines().forEach(line -> {
            int num = Integer.parseInt(line);
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        });

        List<Integer> frequent = frequency.keySet().stream().sorted(Comparator.comparingInt(frequency::get).reversed()).toList();

        return frequent.get(0) * frequent.get(1) * frequent.get(2);
    }

    @Override
    public Object part2(PuzzleInput input) {
        Map<Integer, Integer> frequency = new HashMap<>();
        input.getLines().forEach(line -> {
            int num = Integer.parseInt(line);
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        });

        List<Integer> frequent = frequency.keySet().stream().sorted(Comparator.comparingInt(frequency::get)).toList();

        return frequent.get(0) * frequent.get(1) * frequent.get(2);
    }
}
