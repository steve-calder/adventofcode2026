package com.github.stevecalder.adventofcode2026.puzzles;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;

import com.github.stevecalder.adventofcode2026.util.InputUtil;

public class PuzzleDay6 extends Puzzle {
    private Map<String, Set<String>> lightMap = new HashMap<>();

    public PuzzleDay6(InputUtil inputUtil) throws IOException, InterruptedException {
        super(6, inputUtil);
        List<String> input = inputUtil.getInput("6");

        for (String line : input) {
            String[] tokens = line.split("-");
            String start = tokens[0];
            String[] ends = tokens[1].split(",");

            if (!lightMap.containsKey(start)) {
                lightMap.put(start, new HashSet<>());
            }

            lightMap.get(start).addAll(Arrays.asList(ends));

            for (String end : ends) {
                if (!lightMap.containsKey(end)) {
                    lightMap.put(end, new HashSet<>());
                }
                lightMap.get(end).add(start);
            }
        }
    }

    @Override
    public Object part1() {
        int stepsToMiddle = ((int) Math.sqrt((double) lightMap.size())) - 1;

        List<String> corners = new ArrayList<>();
        for (String k : lightMap.keySet()) {
            if (lightMap.get(k).size() == 2) {
                corners.add(k);
            }

            if (corners.size() == 4) {
                break;
            }
        }

        Set<String> answer = new HashSet<>(lightMap.keySet());

        for (String corner : corners) {
            Set<String> middleStepNodes = new HashSet<>();
            Set<String> visitedNodes = new HashSet<>();

            Queue<LightSteps> queue = new LinkedList<>();
            visitedNodes.add(corner);
            queue.add(new LightSteps(corner, 0));

            while (!queue.isEmpty()) {
                LightSteps lightSteps = queue.poll();

                for (String nextLight : lightMap.get(lightSteps.light())) {
                    if (!visitedNodes.contains(nextLight)) {
                        visitedNodes.add(nextLight);
                        if (lightSteps.steps() + 1 == stepsToMiddle) {
                            middleStepNodes.add(nextLight);
                        } else {
                            queue.add(new LightSteps(nextLight, lightSteps.steps() + 1));
                        }
                    }
                }
            }

            answer.retainAll(middleStepNodes);
        }

        if (answer.size() > 1) {
            throw new RuntimeException("Should only have one answer");
        }

        String result = "";

        for (String a : answer) {
            result = a;
        }

        return result;
    }

    public record LightSteps(String light, Integer steps) {

    }

    @Override
    public Object part2() {
        List<Coord> knownCoords = new ArrayList<>();
        knownCoords.add(new Coord("1", 47, 30));
        knownCoords.add(new Coord("2", 29, 59));
        knownCoords.add(new Coord("3", 56, 35));

        for (String key : this.lightMap.keySet()) {
            Set<Coord> results = triangulate("2026", knownCoords);
            if (results.size() == 1) {
                for (Coord a : results) {
                    return "" + a.x() + "," + a.y();
                }
            }

            results = triangulate(key, knownCoords);
            if (results.size() == 1) {
                knownCoords.addAll(results);
            }
        }

        return "Failed!";
    }

    private Set<Coord> triangulate(String target, List<Coord> coords) {
        Set<Coord> results = new HashSet<>();

        for (Coord c : coords) {
            int distance = getShortestDistance(c.id, target);
            Set<Coord> possibleResults = getPossibleCoords(target, c.x(), c.y(), distance);

            if (results.isEmpty()) {
                results = possibleResults;
            } else {
                results.retainAll(possibleResults);
            }
        }

        return results;
    }

    private int getShortestDistance(String start, String end) {
        Set<String> visitedNodes = new HashSet<>();

        Queue<LightSteps> queue = new LinkedList<>();
        visitedNodes.add(start);
        queue.add(new LightSteps(start, 0));

        while (!queue.isEmpty()) {
            LightSteps lightSteps = queue.poll();

            for (String nextLight : lightMap.get(lightSteps.light())) {
                if (nextLight.equals(end)) {
                    return lightSteps.steps() + 1;
                }

                if (!visitedNodes.contains(nextLight)) {
                    visitedNodes.add(nextLight);
                    queue.add(new LightSteps(nextLight, lightSteps.steps() + 1));
                }
            }
        }

        throw new RuntimeException("Didn't find the end node " + end);
    }

    private Set<Coord> getPossibleCoords(String targetId, int x, int y, int distance) {
        Set<Coord> coords = new HashSet<>();

        for (int i = 0; i < distance; i++) {
            coords.add(new Coord(targetId, x - distance + i, y + i));
            coords.add(new Coord(targetId, x + distance - i, y - i));
            coords.add(new Coord(targetId, x + i, y + distance - i));
            coords.add(new Coord(targetId, x - i, y - distance + i));
        }

        return coords;
    }

    public record Coord(String id, Integer x, Integer y) {
        @Override
        public boolean equals(Object o) {
            if (o instanceof Coord) {
                Coord c = (Coord) o;
                return this.id.equals(c.id) && this.x.equals(c.x) && this.y.equals(c.y);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, x, y);
        }
    }

}
