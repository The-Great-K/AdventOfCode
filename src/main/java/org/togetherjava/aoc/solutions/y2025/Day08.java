package org.togetherjava.aoc.solutions.y2025;

import org.togetherjava.aoc.core.math.Distance;
import org.togetherjava.aoc.core.math.Point3D;
import org.togetherjava.aoc.core.utils.Tuple;
import org.togetherjava.aoc.internal.puzzle.AdventDay;
import org.togetherjava.aoc.internal.puzzle.PuzzleInput;
import org.togetherjava.aoc.internal.puzzle.PuzzleSolution;

import java.rmi.UnexpectedException;
import java.util.*;

// union sort algorithm recommended by @Zabuzard
@AdventDay(day=8)
public class Day08 implements PuzzleSolution {
    @Override
    public Object part1(PuzzleInput input) {
        List<Point3D> points = new ArrayList<>();
        List<CircuitPair> pairs = new ArrayList<>();

        for (String line : input.getLines()) {
            points.add(Point3D.of(Double.parseDouble(line.split(",")[0]),
                    Double.parseDouble(line.split(",")[1]), Double.parseDouble(line.split(",")[2])));
        }

        for (int i = 0; i < points.size(); i++) {
            Point3D point = points.get(i);
            for (int j = i + 1; j < points.size(); j++) {
                Point3D comparingPoint = points.get(j);
                if (comparingPoint.equals(point)) continue;

                pairs.add(CircuitPair.of(point, comparingPoint));

//                if (!pairs.contains(pair)) pairs.add(pair);
            }
        }

        pairs = pairs.stream().sorted(Comparator.comparing(t -> Distance.euclidean3d(t.getA(), t.getB()))).toList();

        Map<Long, Set<Point3D>> circuits = new HashMap<>();

        long id = 0;
        for (Point3D point : points) {
            circuits.put(id++, new HashSet<>(Set.of(point)));
        }

        for (int i = 0; i < 1000; i++) {
            Tuple<Point3D, Point3D> pair = pairs.get(i);

            union(circuits, pair.getA(), pair.getB());
        }

        List<Integer> circuitSizes = circuits.values().stream().sorted(Comparator.comparing(Set::size)).mapToInt(Set::size).boxed().toList();

        return circuitSizes.get(circuitSizes.size() - 1) * circuitSizes.get(circuitSizes.size() - 2) * circuitSizes.get(circuitSizes.size() - 3);
    }

    @Override
    public Object part2(PuzzleInput input) {
        List<Point3D> points = new ArrayList<>();
        List<CircuitPair> pairs = new ArrayList<>();

        for (String line : input.getLines()) {
            points.add(Point3D.of(Double.parseDouble(line.split(",")[0]),
                    Double.parseDouble(line.split(",")[1]), Double.parseDouble(line.split(",")[2])));
        }

        for (int i = 0; i < points.size(); i++) {
            Point3D point = points.get(i);
            for (int j = i + 1; j < points.size(); j++) {
                Point3D comparingPoint = points.get(j);
                if (comparingPoint.equals(point)) continue;

                pairs.add(CircuitPair.of(point, comparingPoint));

//                if (!pairs.contains(pair)) pairs.add(pair);
            }
        }

        pairs = pairs.stream().sorted(Comparator.comparing(t -> Distance.euclidean3d(t.getA(), t.getB()))).toList();

        Map<Long, Set<Point3D>> circuits = new HashMap<>();

        long id = 0;
        for (Point3D point : points) {
            circuits.put(id++, new HashSet<>(Set.of(point)));
        }

        for (Tuple<Point3D, Point3D> pair : pairs) {
            union(circuits, pair.getA(), pair.getB());

            if (circuits.size() == 1) return (long) pair.getA().x() * (long) pair.getB().x();
        }

        return 0;
    }


    private long find(Map<Long, Set<Point3D>> circuits, Point3D point) {
        for (Long circuitId : circuits.keySet()) {
            if (circuits.get(circuitId).contains(point)) return circuitId;
        }

        throw new RuntimeException("No circuit found for " + point);
    }

    private void union(Map<Long, Set<Point3D>> circuits, Point3D a, Point3D b) {
        long aRep = find(circuits, a);
        long bRep = find(circuits, b);

        if (aRep == bRep) return;

        circuits.get(aRep).addAll(circuits.get(bRep));

        circuits.remove(bRep);
    }

    private static class CircuitPair extends Tuple<Point3D, Point3D> {
        public CircuitPair(Point3D a, Point3D b) {
            super(a, b);
        }

        public static CircuitPair of(Point3D a, Point3D b) {
            return new CircuitPair(a, b);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            CircuitPair pair = (CircuitPair) o;
            return (Objects.equals(a, pair.a) && Objects.equals(b, pair.b)) || (Objects.equals(a, pair.b) && Objects.equals(b, pair.a));
        }
    }
}
