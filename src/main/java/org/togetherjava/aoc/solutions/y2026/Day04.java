package org.togetherjava.aoc.solutions.y2026;

import org.togetherjava.aoc.internal.puzzle.AdventDay;
import org.togetherjava.aoc.internal.puzzle.PuzzleInput;
import org.togetherjava.aoc.internal.puzzle.PuzzleSolution;

import java.util.*;

@AdventDay(day=4)
public class Day04 implements PuzzleSolution {
    @Override
    public Object part1(PuzzleInput input) {
        List<String> barcodes = input.getLines();
        int instructions = 0;

        barcodeLoop:
        for (String barcode : barcodes) {
            int uniques = Math.toIntExact(barcode.chars().distinct().filter(c -> c != '?').count());
            if (uniques <= 1) {
                instructions++;
                continue;
            }
            interval:
            for (int i = uniques; i < barcode.length(); i++) {
                String current = barcode.substring(0, i);
                for (int j = 1; j < barcode.length() / i; j++) {
                    String next = barcode.substring(j*i, (1+j)*i);
                    if (!matches(current, next)) continue interval;
                    current = merge(current, next);
                }
                String finalCheck = barcode.substring(barcode.length() - barcode.length() % i);
                if (matches(current.substring(0, finalCheck.length()), finalCheck)) {
                    instructions += i;
                    continue barcodeLoop;
                }
            }
            instructions += barcode.length();
        }

        return instructions;
    }

    @Override
    public Object part2(PuzzleInput input) {
        String barcode = input.rawInput().replace("\n", "");
        int instructions = 0;

        interval:
        for (int i = 1; i < barcode.length(); i++) {
            String current = barcode.substring(0, i);
            for (int j = 1; j < barcode.length() / i; j++) {
                String next = barcode.substring(j*i, (1+j)*i);
                if (!matches(current, next)) continue interval;
                current = merge(current, next);
            }
            String finalCheck = barcode.substring(barcode.length() - barcode.length() % i);
            if (matches(current.substring(0, finalCheck.length()), finalCheck)) {
                instructions = i;
                break;
            }
        }

        return instructions;
    }

    private boolean matches(String a, String b) {
        if (a == null || b == null || a.length() != b.length()) return false;

        for (int i = 0; i < a.length(); i++) {
            char ca = a.charAt(i);
            char cb = b.charAt(i);

            if (ca != cb && ca != '?' && cb != '?') return false;
        }
        return true;
    }

    private String merge(String a, String b) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < a.length(); i++) {
            char ca = a.charAt(i);
            char cb = b.charAt(i);

            if (ca == '?') sb.append(cb);
            else sb.append(ca);
        }
        return sb.toString();
    }
}
