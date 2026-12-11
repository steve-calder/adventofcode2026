package com.github.stevecalder.adventofcode2026.puzzles;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

import com.github.stevecalder.adventofcode2026.puzzles.day10.AStep;
import com.github.stevecalder.adventofcode2026.puzzles.day10.Step;
import com.github.stevecalder.adventofcode2026.util.InputUtil;

public class PuzzleDay10 extends Puzzle {
    List<char[][]> puzzles = new ArrayList<>();

    public PuzzleDay10(InputUtil inputUtil) throws IOException, InterruptedException {
        super(10, inputUtil);

        List<String> input = inputUtil.getInput("10");
        ArrayList<String> puzzleLines = new ArrayList<>();

        for (String line : input) {
            if (line.trim().length() == 0) {
                this.puzzles.add(buildBoard(puzzleLines));
                puzzleLines = new ArrayList<>();
            } else {
                puzzleLines.add(line);
            }
        }

        if (puzzleLines.size() > 0) {
            this.puzzles.add(buildBoard(puzzleLines));
        }
    }

    private char[][] buildBoard(ArrayList<String> puzzleLines) {
        char[][] board = new char[puzzleLines.size()][puzzleLines.get(0).length()];

        for (int r = 0; r < puzzleLines.size(); r++) {
            for (int c = 0; c < puzzleLines.get(r).length(); c++) {
                board[r][c] = puzzleLines.get(r).charAt(c);
            }
        }

        return board;
    }

    @Override
    public Object part1() {
        long total = 1;

        for (char[][] puzzle : puzzles) {
            List<Step> starts = getStarts(puzzle, '@');
            List<Step> results = new ArrayList<>();
            bfsLoop: for (Step start : starts) {
                Set<Step> visited = new HashSet<>();

                Queue<Step> q = new LinkedList<>();
                visited.add(start);
                q.add(start);

                while (!q.isEmpty()) {
                    Step curr = q.poll();

                    if (puzzle[curr.getR()][curr.getC()] == 'S') {
                        results.add(curr);
                        continue bfsLoop;
                    }

                    if (puzzle[curr.getR() - 1][curr.getC()] == '.' || puzzle[curr.getR() - 1][curr.getC()] == 'S') {
                        Step nextStep = new Step(curr.getR() - 1, curr.getC(), curr.getStep() + 1);
                        if (!visited.contains(nextStep)) {
                            visited.add(nextStep);
                            q.add(nextStep);
                        }
                    }

                    if (puzzle[curr.getR() + 1][curr.getC()] == '.' || puzzle[curr.getR() + 1][curr.getC()] == 'S') {
                        Step nextStep = new Step(curr.getR() + 1, curr.getC(), curr.getStep() + 1);
                        if (!visited.contains(nextStep)) {
                            visited.add(nextStep);
                            q.add(nextStep);
                        }
                    }

                    if (puzzle[curr.getR()][curr.getC() - 1] == '.' || puzzle[curr.getR()][curr.getC() - 1] == 'S') {
                        Step nextStep = new Step(curr.getR(), curr.getC() - 1, curr.getStep() + 1);
                        if (!visited.contains(nextStep)) {
                            visited.add(nextStep);
                            q.add(nextStep);
                        }
                    }

                    if (puzzle[curr.getR()][curr.getC() + 1] == '.' || puzzle[curr.getR()][curr.getC() + 1] == 'S') {
                        Step nextStep = new Step(curr.getR(), curr.getC() + 1, curr.getStep() + 1);
                        if (!visited.contains(nextStep)) {
                            visited.add(nextStep);
                            q.add(nextStep);
                        }
                    }

                }
            }

            int totalSteps = 0;
            for (Step s : results) {
                totalSteps += s.getStep();
            }

            total *= totalSteps;
        }

        return total;
    }

    @Override
    public Object part2() {
        long total = 1;

        for (char[][] puzzle : puzzles) {
            Step[][] heuristicBoard = this.buildHueristic(puzzle);

            List<int[]> starts = new ArrayList<>();
            int maxF = Integer.MAX_VALUE;
            for (int i = 0; i < puzzle[1].length; i++) {
                if (puzzle[1][i] == '@') {
                    starts.add(new int[] { 1, i });
                    if (heuristicBoard[1][i].getStep() < maxF) {
                        maxF = heuristicBoard[1][i].getStep();
                    }
                }
            }

            AStep startAStep = new AStep(starts, maxF, 0);
            Set<AStep> visited = new HashSet<>();

            PriorityQueue<AStep> queue = new PriorityQueue<>();
            queue.offer(startAStep);

            while (!queue.isEmpty()) {
                AStep curr = queue.poll();

                if (visited.contains(curr)) {
                    continue;
                }

                visited.add(curr);

                boolean completed = true;
                for (int[] point : curr.getPoints()) {
                    completed = completed && puzzle[point[0]][point[1]] == 'S';
                }

                if (completed) {
                    total *= curr.getStep();
                    break;
                }

                boolean newDownPoints = false;
                List<int[]> downPoints = new ArrayList<>();
                int maxDownF = 0;
                for (int[] point : curr.getPoints()) {
                    int r = point[0];
                    int c = point[1];

                    if (puzzle[r + 1][c] != '#') {
                        downPoints.add(new int[] { r + 1, c });
                        if (heuristicBoard[r + 1][c].getStep() > maxDownF) {
                            maxDownF = heuristicBoard[r + 1][c].getStep();
                        }
                        newDownPoints = true;
                    } else {
                        downPoints.add(new int[] { r, c });
                        if (heuristicBoard[r][c].getStep() > maxDownF) {
                            maxDownF = heuristicBoard[r][c].getStep();
                        }
                    }
                }

                if (newDownPoints) {
                    AStep downAStep = new AStep(downPoints, maxDownF, curr.getStep() + 1);

                    queue.offer(downAStep);
                }

                boolean newUpPoints = false;
                List<int[]> upPoints = new ArrayList<>();
                int maxUpF = 0;
                for (int[] point : curr.getPoints()) {
                    int r = point[0];
                    int c = point[1];

                    if (puzzle[r - 1][c] != '#') {
                        upPoints.add(new int[] { r - 1, c });
                        if (heuristicBoard[r - 1][c].getStep() > maxUpF) {
                            maxUpF = heuristicBoard[r - 1][c].getStep();
                        }
                        newUpPoints = true;
                    } else {
                        upPoints.add(new int[] { r, c });
                        if (heuristicBoard[r][c].getStep() > maxUpF) {
                            maxUpF = heuristicBoard[r][c].getStep();
                        }
                    }
                }

                if (newUpPoints) {
                    AStep upAStep = new AStep(upPoints, maxUpF, curr.getStep() + 1);

                    queue.offer(upAStep);
                }

                boolean newLeftPoints = false;
                List<int[]> leftPoints = new ArrayList<>();
                int maxLeftF = 0;
                for (int[] point : curr.getPoints()) {
                    int r = point[0];
                    int c = point[1];

                    if (puzzle[r][c - 1] != '#') {
                        leftPoints.add(new int[] { r, c - 1 });
                        if (heuristicBoard[r][c - 1].getStep() > maxLeftF) {
                            maxLeftF = heuristicBoard[r][c - 1].getStep();
                        }
                        newLeftPoints = true;
                    } else {
                        leftPoints.add(new int[] { r, c });
                        if (heuristicBoard[r][c].getStep() > maxLeftF) {
                            maxLeftF = heuristicBoard[r][c].getStep();
                        }
                    }
                }

                if (newLeftPoints) {
                    AStep leftAStep = new AStep(leftPoints, maxLeftF, curr.getStep() + 1);

                    queue.offer(leftAStep);
                }

                boolean newRightPoints = false;
                List<int[]> rightPoints = new ArrayList<>();
                int maxRightF = 0;
                for (int[] point : curr.getPoints()) {
                    int r = point[0];
                    int c = point[1];

                    if (puzzle[r][c + 1] != '#') {
                        rightPoints.add(new int[] { r, c + 1 });
                        if (heuristicBoard[r][c + 1].getStep() > maxRightF) {
                            maxRightF = heuristicBoard[r][c + 1].getStep();
                        }
                        newRightPoints = true;
                    } else {
                        rightPoints.add(new int[] { r, c });
                        if (heuristicBoard[r][c].getStep() > maxRightF) {
                            maxRightF = heuristicBoard[r][c].getStep();
                        }
                    }
                }

                if (newRightPoints) {
                    AStep rightAStep = new AStep(rightPoints, maxRightF, curr.getStep() + 1);

                    queue.offer(rightAStep);
                }
            }
        }

        return total;
    }

    private List<Step> getStarts(char[][] puzzle, char startChar) {
        List<Step> starts = new ArrayList<>();

        for (int r = 0; r < puzzle.length; r++) {
            for (int c = 0; c < puzzle[r].length; c++) {
                if (puzzle[r][c] == startChar) {
                    Step start = new Step(r, c, 0);
                    starts.add(start);
                }
            }
        }

        return starts;
    }

    private Step[][] buildHueristic(char[][] puzzle) {
        Step[][] hueristicBoard = new Step[puzzle.length][puzzle[0].length];

        List<Step> starts = getStarts(puzzle, 'S');
        for (Step start : starts) {
            Set<Step> visited = new HashSet<>();

            Queue<Step> q = new LinkedList<>();
            visited.add(start);
            q.add(start);

            while (!q.isEmpty()) {
                Step curr = q.poll();

                hueristicBoard[curr.getR()][curr.getC()] = curr;

                if (puzzle[curr.getR() - 1][curr.getC()] == '.' || puzzle[curr.getR() - 1][curr.getC()] == '@') {
                    Step nextStep = new Step(curr.getR() - 1, curr.getC(), curr.getStep() + 1);
                    if (!visited.contains(nextStep)) {
                        visited.add(nextStep);
                        q.add(nextStep);
                    }
                }

                if (puzzle[curr.getR() + 1][curr.getC()] == '.' || puzzle[curr.getR() + 1][curr.getC()] == '@') {
                    Step nextStep = new Step(curr.getR() + 1, curr.getC(), curr.getStep() + 1);
                    if (!visited.contains(nextStep)) {
                        visited.add(nextStep);
                        q.add(nextStep);
                    }
                }

                if (puzzle[curr.getR()][curr.getC() - 1] == '.' || puzzle[curr.getR()][curr.getC() - 1] == '@') {
                    Step nextStep = new Step(curr.getR(), curr.getC() - 1, curr.getStep() + 1);
                    if (!visited.contains(nextStep)) {
                        visited.add(nextStep);
                        q.add(nextStep);
                    }
                }

                if (puzzle[curr.getR()][curr.getC() + 1] == '.' || puzzle[curr.getR()][curr.getC() + 1] == '@') {
                    Step nextStep = new Step(curr.getR(), curr.getC() + 1, curr.getStep() + 1);
                    if (!visited.contains(nextStep)) {
                        visited.add(nextStep);
                        q.add(nextStep);
                    }
                }

            }
        }

        return hueristicBoard;
    }

}
