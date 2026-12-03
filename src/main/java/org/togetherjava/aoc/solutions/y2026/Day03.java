package org.togetherjava.aoc.solutions.y2026;

import org.togetherjava.aoc.internal.puzzle.AdventDay;
import org.togetherjava.aoc.internal.puzzle.PuzzleInput;
import org.togetherjava.aoc.internal.puzzle.PuzzleSolution;

@AdventDay(day=3)
public class Day03 implements PuzzleSolution {
    @Override
    public Object part1(PuzzleInput input) {
        char[][] map = input.toCharGrid();
        int width = map[0].length;
        int height = map.length;

        int squares = 0;

        for (int row = 0; row < height - 1; row++) {
            for (int col = 0; col < width; col++) {
                if (map[row][col] == '#') {
                    for (int mod = 1; mod < width - col && mod < height - row; mod++) {
                        if (map[row][col+mod] == '#' && map[row+mod][col] == '#' && map[row+mod][col+mod] == '#') squares++;
                    }
                }
            }
        }

        return squares;
    }

    @Override
    public Object part2(PuzzleInput input) {
        char[][] map = input.toCharGrid();
        int width = map[0].length;
        int height = map.length;

        int squares = 0;

        for (int row = 0; row < height - 1; row++) {
            for (int col = 0; col < width; col++) {
                if (map[row][col] == '#') {
                    for (int modX = 1; modX < width - col && modX < height - row; modX++) {
                        for (int modY = 0; modY < height - row; modY++) {
                            try {
                                if (map[row + modY][col + modX] == '#' && map[row + modY + modX][col + modX - modY] == '#' && map[row + modX][col - modY] == '#')
                                    squares++;
                            } catch (ArrayIndexOutOfBoundsException _) {}
                        }
                    }
                }
            }
        }

        return squares;
    }
}
