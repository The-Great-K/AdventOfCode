package org.togetherjava.aoc.solutions.y2025;

import org.togetherjava.aoc.core.math.matrix.Matrix;
import org.togetherjava.aoc.internal.puzzle.AdventDay;
import org.togetherjava.aoc.internal.puzzle.PuzzleInput;
import org.togetherjava.aoc.internal.puzzle.PuzzleSolution;

import java.util.*;

@AdventDay(day=7)
public class Day07 implements PuzzleSolution {
    @Override
    public Object part1(PuzzleInput input) {
        int timesSplit = 0;

        Matrix<Character> tachyonManifold = input.toCharMatrix();

        Set<Integer> tachyonBeams = new HashSet<>();
        tachyonBeams.add(input.getLines().getFirst().indexOf("S"));

        for (int i = 1; i < input.getLines().size(); i++) {
            Set<Integer> beamsToAdd = new HashSet<>();
            Set<Integer> beamsToRemove = new HashSet<>();
            for (Integer beam : tachyonBeams) {
                if (tachyonManifold.get(i, beam).equals('^')) {
                    timesSplit++;

                    beamsToAdd.add(beam + 1);
                    beamsToAdd.add(beam - 1);
                    beamsToRemove.add(beam);
                }
            }
            tachyonBeams.removeAll(beamsToRemove);
            tachyonBeams.addAll(beamsToAdd);
        }

        return timesSplit;
    }

    @Override
    public Object part2(PuzzleInput input) {
        Matrix<Character> tachyonManifold = input.toCharMatrix();

        Map<Integer, Long> tachyonBeams = new HashMap<>(); // location | quantum beams
        tachyonBeams.put(input.getLines().getFirst().indexOf("S"), 1L);

        for (int i = 1; i < input.getLines().size(); i++) {
            Map<Integer, Long> beamsToAdd = new HashMap<>();
            Map<Integer, Long> beamsToRemove = new HashMap<>();
            for (Integer beam : tachyonBeams.keySet()) {
                if (tachyonManifold.get(i, beam).equals('^')) {
                    beamsToAdd.put(beam - 1, beamsToAdd.getOrDefault(beam - 1, 0L) + tachyonBeams.get(beam));
                    beamsToAdd.put(beam + 1, beamsToAdd.getOrDefault(beam + 1, 0L) + tachyonBeams.get(beam));
                    beamsToRemove.put(beam, tachyonBeams.get(beam));
                }
            }
            beamsToRemove.forEach((location, beamCount) -> tachyonBeams.put(location, tachyonBeams.getOrDefault(location, 0L) - beamCount));
            beamsToAdd.forEach((location, beamCount) -> tachyonBeams.put(location, tachyonBeams.getOrDefault(location, 0L) + beamCount));
        }

        return tachyonBeams.values().stream().mapToLong(Long::longValue).sum();
    }
}
