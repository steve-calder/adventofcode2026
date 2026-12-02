package com.github.stevecalder.adventofcode2026.puzzles;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.github.stevecalder.adventofcode2026.util.InputUtil;

public class PuzzleDay2 extends Puzzle {
    private List<String> input;

    public PuzzleDay2(InputUtil inputUtil) throws IOException, InterruptedException {
        super(2, inputUtil);

        this.input = inputUtil.getInput("2");
    }

    @Override
    public Object part1() {
        Map<Character, Integer> positions = new HashMap<>(Map.of(
                'r', 0,
                'o', 1,
                'y', 2,
                'g', 3,
                'b', 4,
                'v', 5));

        int currentPosition = 0;
        String program = this.input.get(0);

        int totalDistance = 0;

        for (int i = 0; i < program.length(); i++) {
            Character move = program.charAt(i);
            int nextPosition = positions.get(move);

            int distance = nextPosition - currentPosition;
            if (distance <= 0) {
                distance += 6;
            }

            totalDistance += distance;
            currentPosition = nextPosition;
        }

        return totalDistance;
    }

    @Override
    public Object part2() {
        Map<Character, Integer> positionCounts = new HashMap<>(Map.of(
                'r', 0,
                'o', 0,
                'y', 0,
                'g', 0,
                'b', 0,
                'v', 0));

        String program = this.input.get(0);

        for (int i = 0; i < program.length(); i++) {
            Character move = program.charAt(i);

            positionCounts.put(move, positionCounts.get(move) + 1);
        }

        int totalDistance = 0;
        int nextStep = 5;

        if (positionCounts.get('r') > 0) {
            totalDistance += positionCounts.get('r') * 6;
        }

        if (positionCounts.get('v') > 0) {
            totalDistance += nextStep;
            totalDistance += (positionCounts.get('v') - 1) * 6;
        } else {
            nextStep--;
        }

        if (positionCounts.get('b') > 0) {
            totalDistance += nextStep;
            totalDistance += (positionCounts.get('b') - 1) * 6;
            nextStep = 5;
        } else {
            nextStep--;
        }

        if (positionCounts.get('g') > 0) {
            totalDistance += nextStep;
            totalDistance += (positionCounts.get('g') - 1) * 6;
            nextStep = 5;
        } else {
            nextStep--;
        }

        if (positionCounts.get('y') > 0) {
            totalDistance += nextStep;
            totalDistance += (positionCounts.get('y') - 1) * 6;
            nextStep = 5;
        } else {
            nextStep--;
        }

        if (positionCounts.get('o') > 0) {
            totalDistance += nextStep;
            totalDistance += (positionCounts.get('o') - 1) * 6;
        }

        return totalDistance;
    }
}
