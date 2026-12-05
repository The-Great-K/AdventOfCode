package org.togetherjava.aoc.solutions.y2026;

import org.togetherjava.aoc.core.utils.Regex;
import org.togetherjava.aoc.internal.puzzle.AdventDay;
import org.togetherjava.aoc.internal.puzzle.PuzzleInput;
import org.togetherjava.aoc.internal.puzzle.PuzzleSolution;

import java.util.*;
import java.util.function.Function;

@AdventDay(day=5)
public class Day05 implements PuzzleSolution {
    @Override
    public Object part1(PuzzleInput input) {
        List<Function<Integer, Integer>> buttons = Arrays.stream(input.rawInput().strip().split(" "))
                .map(b -> {
                    Function<Integer, Integer> button;
                    if (b.matches("\\[\\d->\\d]")) {
                        button = n -> {
                            List<String> matches = Regex.parseInts(b).stream().map(String::valueOf).toList();
                            return Integer.parseInt(Integer.toString(n).replace(matches.get(0), matches.get(1)));
                        };
                    } else if (b.matches("\\[\\*\\d]")) {
                        button = n -> n * Regex.parseInts(b).getFirst();
                    } else if (b.matches("\\[/\\d]")) {
                        button = n -> n / Regex.parseInts(b).getFirst();
                    } else if (b.matches("\\[\\d]")) {
                        button = n -> n * 10 + Regex.parseInts(b).getFirst();
                    } else if (b.equals("[oct]")) {
                        button = n -> Integer.parseInt(Integer.toString(n, 8));
                    } else if (b.equals("[bksp]")) {
                        button = n -> n / 10;
                    } else throw new IllegalArgumentException("Invalid input: " + b);
                    return button;
                }).toList();

        Set<Integer> reachable = new HashSet<>();

        for (int i = 0; i < buttons.size(); i++) {
            int n = buttons.get(i).apply(0);
            reachable.add(n);
            for (int j = 0; j < buttons.size(); j++) {
                int m = buttons.get(j).apply(n);
                reachable.add(buttons.get(i).apply(m));
                for (int k = 0; k < buttons.size(); k++) {
                    reachable.add(buttons.get(k).apply(m));
                }
            }
        }

        return reachable.stream().mapToInt(Integer::intValue).sum();
    }

    @Override
    public Object part2(PuzzleInput input) {
        List<Function<Integer, Integer>> buttons = Arrays.stream(input.rawInput().strip().split(" "))
                .map(b -> {
                    Function<Integer, Integer> button;
                    if (b.matches("\\[\\d->\\d]")) {
                        button = n -> {
                            List<String> matches = Regex.parseInts(b).stream().map(String::valueOf).toList();
                            return Integer.parseInt(Integer.toString(n).replace(matches.get(0), matches.get(1)));
                        };
                    } else if (b.matches("\\[\\*\\d]")) {
                        button = n -> n * Regex.parseInts(b).getFirst();
                    } else if (b.matches("\\[/\\d]")) {
                        button = n -> n / Regex.parseInts(b).getFirst();
                    } else if (b.matches("\\[\\d]")) {
                        button = n -> n * 10 + Regex.parseInts(b).getFirst();
                    } else if (b.equals("[oct]")) {
                        button = n -> Integer.parseInt(Integer.toString(n, 8));
                    } else if (b.equals("[bksp]")) {
                        button = n -> n / 10;
                    } else throw new IllegalArgumentException("Invalid input: " + b);
                    return button;
                }).toList();

        Set<Integer> reachable = new HashSet<>();

        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        while (!stack.isEmpty()) {
            int n = stack.pop();
            for (Function<Integer, Integer> button : buttons) {
                int m = button.apply(n);
                if (m > 9999) continue;
                if (!reachable.contains(m)) {
                    reachable.add(m);
                    stack.push(m);
                }
            }
        }


        return reachable.stream().mapToInt(Integer::intValue).sum();
    }
}
