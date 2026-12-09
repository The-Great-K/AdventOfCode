package org.togetherjava.aoc.solutions.y2026;

import lombok.Getter;
import org.togetherjava.aoc.core.math.Direction;
import org.togetherjava.aoc.core.math.matrix.Matrix;
import org.togetherjava.aoc.core.math.matrix.MatrixPosition;
import org.togetherjava.aoc.internal.puzzle.AdventDay;
import org.togetherjava.aoc.internal.puzzle.PuzzleInput;
import org.togetherjava.aoc.internal.puzzle.PuzzleSolution;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.regex.Pattern;

@AdventDay(day=6)
public class Day06 implements PuzzleSolution {
    @Override
    public Object part1(PuzzleInput input) {
        for (String line : input.getLines()) {
            Light light = Light.get(Integer.parseInt(line.split("-")[0]));
            Arrays.stream(line.split("-")[1].split(",")).mapToInt(Integer::parseInt).forEach(light::addConnection);
        }

        Set<Light> lights = new HashSet<>(Light.LIGHTS.values());
        Set<Light> toRemove = new HashSet<>();

        while (lights.size() > 1) {
            for (Light light : lights) {
                if (!light.complete()) toRemove.add(light);
            }
            toRemove.forEach(Light::deactivate);
            lights.removeAll(toRemove);
            toRemove.clear();
        }

        return lights.toArray(new Light[0])[0].getId();
    }

    @Override
    public Object part2(PuzzleInput input) {
        Light.LIGHTS.clear(); // clear from pt 1

        int length = (int) Math.sqrt((double) Pattern.compile("\\d+").matcher(input.rawInput()).results()
                .mapToInt(m -> Integer.parseInt(m.group())).distinct().count());

        Matrix<Integer> grid = new Matrix<>(length, length);

        for (String line : input.getLines()) {
            Light light = Light.get(Integer.parseInt(line.split("-")[0]));
            Arrays.stream(line.split("-")[1].split(",")).mapToInt(Integer::parseInt).forEach(light::addConnection);
        }

        Light start = null;
        for (Light light : Light.LIGHTS.values()) {
            if (light.getConnected().size() == 2) { // find a corner
                start = light;
                grid.set(0, 0, light.getId());
                break;
            }
        }

        Set<Integer> lastLine = new HashSet<>();
        Set<Integer> currentLine = new HashSet<>();
        Set<Integer> corners = new HashSet<>();
        Light current = start;
        MatrixPosition position = new MatrixPosition(0, 0);
        Direction direction = Direction.EAST;
        l: while (!position.equals(new MatrixPosition(length/2, length/2))) {
            for (Light light : current.getConnectedLights()) {
                if (!light.complete() && Collections.disjoint(light.getConnected(), lastLine) && !corners.contains(light.getId())) {
                    position = position.move(direction);
                    grid.set(position, light.getId());
                    current.deactivate();
                    currentLine.add(current.getId());
                    current = light;
                    if (length - position.row() - 1 == position.col() ||
                            length - position.row() == length - position.col() && position.row() > length / 2 ||
                            length - position.row() == length - position.col() - 1 && position.row() <= length / 2) {
                        direction = direction.rotateRight(); // corner
                        lastLine.clear();
                        lastLine.addAll(currentLine);
                        currentLine.clear();
                        corners.add(current.getId());
                    }
                    continue l;
                }
            }
        }

        // MATRIX MATH LOL
        Matrix<BigDecimal> Q = new Matrix<>(new BigDecimal[][]
                { {BigDecimal.valueOf(29), BigDecimal.valueOf(5) },
                        { BigDecimal.valueOf(-18), BigDecimal.valueOf(9) } }
        );
        Matrix<BigDecimal> P = new Matrix<>(new BigDecimal[][]
                { {BigDecimal.valueOf(grid.find(2).col() - grid.find(1).col()), BigDecimal.valueOf(grid.find(3).col() - grid.find(1).col()) },
                        {BigDecimal.valueOf(grid.find(2).row() - grid.find(1).row()), BigDecimal.valueOf(grid.find(3).row() - grid.find(1).row()) }, }
        );

        Matrix<BigDecimal> R = multiply(Q, inverse(P));

        Matrix<BigDecimal> p1 = new Matrix<>(2, 1);
        p1.set(0, 0, BigDecimal.valueOf(grid.find(1).col()));
        p1.set(1, 0, BigDecimal.valueOf(grid.find(1).row()));
        Matrix<BigDecimal> q1 = new Matrix<>(2, 1);
        q1.set(0, 0, BigDecimal.valueOf(30));
        q1.set(1, 0, BigDecimal.valueOf(47));

        Matrix<BigDecimal> t = subtractVector(q1, transformVector(R, p1));

        Matrix<BigDecimal> p2026 = new Matrix<>(2, 1);
        p2026.set(0, 0, BigDecimal.valueOf(grid.find(2026).col()));
        p2026.set(1, 0, BigDecimal.valueOf(grid.find(2026).row()));

        Matrix<BigDecimal> q2026 = addVector(transformVector(R, p2026), t);

        return String.format("%d,%d", q2026.get(1, 0).setScale(0, RoundingMode.HALF_UP).intValue(), q2026.get(0, 0).setScale(0, RoundingMode.HALF_UP).intValue());
    }

    private static class Light {
        static final Map<Integer, Light> LIGHTS = new HashMap<>();
        @Getter private final int id;
        private boolean activated;
        @Getter private final List<Integer> connected = new ArrayList<>();

        public Light(int id) {
            this.activated = true;
            this.id = id;
            LIGHTS.put(id, this);
        }

        public boolean activated() {
            return activated;
        }

        public void deactivate() {
            this.activated = false;
        }

        public boolean complete() {
            return getConnectedLights().size() == 4;
        }

        public List<Light> getConnectedLights() {
            return getConnected().stream().map(Light::get).filter(Light::activated).toList();
        }

        public static Light get(int id) {
            if (!LIGHTS.containsKey(id)) LIGHTS.put(id, new Light(id));
            return LIGHTS.get(id);
        }

        public void addConnection(int id) {
            getConnected().add(id);
            get(id).getConnected().add(getId());
        }
    }

    private Matrix<BigDecimal> multiply(BigDecimal scalar, Matrix<BigDecimal> matrix) {
        Matrix<BigDecimal> result = new Matrix<>(matrix.getRows(), matrix.getCols());
        for (Matrix.Entry<BigDecimal> entry : matrix.getEntries()) {
            result.set(entry.row(), entry.col(), entry.value().multiply(scalar));
        }
        return result;
    }

    private Matrix<BigDecimal> multiply(Matrix<BigDecimal> matrix1, Matrix<BigDecimal> matrix2) {
        Matrix<BigDecimal> result = new Matrix<>(matrix1.getRows(), matrix1.getCols());

        result.set(0, 0, matrix1.get(0, 0).multiply(matrix2.get(0, 0)).add(matrix1.get(0, 1).multiply(matrix2.get(1, 0))));
        result.set(0, 1, matrix1.get(0, 0).multiply(matrix2.get(0, 1)).add(matrix1.get(0, 1).multiply(matrix2.get(1, 1))));
        result.set(1, 0, matrix1.get(1, 0).multiply(matrix2.get(0, 0)).add(matrix1.get(1, 1).multiply(matrix2.get(1, 0))));
        result.set(1, 1, matrix1.get(1, 0).multiply(matrix2.get(0, 1)).add(matrix1.get(1, 1).multiply(matrix2.get(1, 1))));

        return result;
    }

    private Matrix<BigDecimal> transformVector(Matrix<BigDecimal> transformer, Matrix<BigDecimal> vector) {
        Matrix<BigDecimal> result = new Matrix<>(2, 1);
        result.set(0, 0, transformer.get(0, 0).multiply(vector.get(0, 0)).add(transformer.get(0, 1).multiply(vector.get(1, 0))));
        result.set(1, 0, transformer.get(1, 0).multiply(vector.get(0, 0)).add(transformer.get(1, 1).multiply(vector.get(1, 0))));
        return result;
    }

    private Matrix<BigDecimal> subtractVector(Matrix<BigDecimal> vector1, Matrix<BigDecimal> vector2) {
        Matrix<BigDecimal> result = new Matrix<>(2, 1);
        result.set(0, 0, vector1.get(0, 0).subtract(vector2.get(0, 0)));
        result.set(1, 0, vector1.get(1, 0).subtract(vector2.get(1, 0)));
        return result;
    }

    private Matrix<BigDecimal> addVector(Matrix<BigDecimal> vector1, Matrix<BigDecimal> vector2) {
        Matrix<BigDecimal> result = new Matrix<>(2, 1);
        result.set(0, 0, vector1.get(0, 0).add(vector2.get(0, 0)));
        result.set(1, 0, vector1.get(1, 0).add(vector2.get(1, 0)));
        return result;
    }

    private BigDecimal determinant(Matrix<BigDecimal> matrix) {
        BigDecimal u1 = matrix.get(0, 0);
        BigDecimal u2 = matrix.get(0, 1);
        BigDecimal v1 = matrix.get(1, 0);
        BigDecimal v2 = matrix.get(1, 1);
        return u1.multiply(v2).subtract(u2.multiply(v1));
    }

    private Matrix<BigDecimal> inverse(Matrix<BigDecimal> matrix) {
        Matrix<BigDecimal> multiplier = new Matrix<>(matrix.getRows(), matrix.getCols());
        multiplier.set(0, 0, matrix.get(1, 1));
        multiplier.set(0, 1, matrix.get(0, 1).negate());
        multiplier.set(1, 0, matrix.get(1, 0).negate());
        multiplier.set(1, 1, matrix.get(0, 0));
        return multiply(BigDecimal.ONE.divide(determinant(matrix), 10, RoundingMode.HALF_UP), multiplier);
    }
}
