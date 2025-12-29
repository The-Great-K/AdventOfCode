package org.togetherjava.aoc.solutions.y2025;

import org.togetherjava.aoc.core.math.Point;
import org.togetherjava.aoc.core.utils.Tuple;
import org.togetherjava.aoc.internal.puzzle.AdventDay;
import org.togetherjava.aoc.internal.puzzle.PuzzleInput;
import org.togetherjava.aoc.internal.puzzle.PuzzleSolution;

import java.util.ArrayList;
import java.util.List;

@AdventDay(day=9)
public class Day09 implements PuzzleSolution {
    @Override
    public Object part1(PuzzleInput input) {
        double largestRectArea = 0;

        List<Point> redTiles = new ArrayList<>();
        for (String line : input.getLines()) {
            redTiles.add(new Point(Double.parseDouble(line.split(",")[0]), Double.parseDouble(line.split(",")[1])));
        }

        for (int i = 0; i < redTiles.size(); i++) {
            Point tile = redTiles.get(i);
            for (int j = i + 1; j < redTiles.size(); j++) {
                Point tile2 = redTiles.get(j);

                if (getArea(tile, tile2) > largestRectArea) {
                    largestRectArea = getArea(tile, tile2);
                }
            }
        }

        return (long) largestRectArea;
    }

    @Override
    public Object part2(PuzzleInput input) {
        return null;
    }

    private double getArea(Point a, Point b) {
        return (Math.abs(a.x() - b.x()) + 1) * (Math.abs(a.y() - b.y()) + 1);
    }
}
