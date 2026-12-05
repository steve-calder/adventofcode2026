package com.github.stevecalder.adventofcode2026.puzzles;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.github.stevecalder.adventofcode2026.puzzles.day5.AppendOperation;
import com.github.stevecalder.adventofcode2026.puzzles.day5.BackspaceOperation;
import com.github.stevecalder.adventofcode2026.puzzles.day5.DivideOperation;
import com.github.stevecalder.adventofcode2026.puzzles.day5.MultiplyOperation;
import com.github.stevecalder.adventofcode2026.puzzles.day5.OctalOperation;
import com.github.stevecalder.adventofcode2026.puzzles.day5.Operation;
import com.github.stevecalder.adventofcode2026.puzzles.day5.ReplaceOperation;
import com.github.stevecalder.adventofcode2026.util.InputUtil;

public class PuzzleDay5 extends Puzzle {
    private List<Operation> operations;

    public PuzzleDay5(InputUtil inputUtil) throws IOException, InterruptedException {
        super(5, inputUtil);

        List<String> input = inputUtil.getInput("5");
        this.operations = new ArrayList<>();

        String[] operationEntries = input.get(0).split(" ");

        for (String operationEntry : operationEntries) {
            if (Pattern.matches("^\\[\\d+\\]$", operationEntry)) {
                Pattern pattern = Pattern.compile("^\\[(\\d+)\\]$");
                Matcher matcher = pattern.matcher(operationEntry);

                if (matcher.find()) {
                    operations.add(new AppendOperation(Integer.parseInt(matcher.group(1))));
                }
            } else if (Pattern.matches("^\\[\\*\\d+\\]$", operationEntry)) {
                Pattern pattern = Pattern.compile("^\\[\\*(\\d+)\\]$");
                Matcher matcher = pattern.matcher(operationEntry);

                if (matcher.find()) {
                    operations.add(new MultiplyOperation(Integer.parseInt(matcher.group(1))));
                }
            } else if (Pattern.matches("^\\[\\/\\d+\\]$", operationEntry)) {
                Pattern pattern = Pattern.compile("^\\[\\/(\\d+)\\]$");
                Matcher matcher = pattern.matcher(operationEntry);

                if (matcher.find()) {
                    operations.add(new DivideOperation(Integer.parseInt(matcher.group(1))));
                }
            } else if (Pattern.matches("^\\[\\d->\\d\\]$", operationEntry)) {
                Pattern pattern = Pattern.compile("^\\[(\\d)->(\\d)\\]$");
                Matcher matcher = pattern.matcher(operationEntry);

                if (matcher.find()) {
                    operations.add(new ReplaceOperation(
                            Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2))));
                }
            } else if (Pattern.matches("^\\[oct]$", operationEntry)) {
                operations.add(new OctalOperation());
            } else if (Pattern.matches("^\\[bksp]$", operationEntry)) {
                operations.add(new BackspaceOperation());
            }
        }
    }

    @Override
    public Object part1() {
        Set<Integer> results = new HashSet<>();
        calculateValuesPart1(0, 0, results);

        int total = 0;

        for (int result : results) {
            total += result;
        }

        return total;
    }

    private void calculateValuesPart1(int num, int level, Set<Integer> values) {
        for (Operation operation : this.operations) {
            int answer = operation.execute(num);
            values.add(answer);

            if (level + 1 < 3) {
                calculateValuesPart1(answer, level + 1, values);
            }
        }
    }

    @Override
    public Object part2() {
        Set<Integer> results = new HashSet<>();
        calculateValuesPart2(0, results);

        int total = 0;

        for (int result : results) {
            total += result;
        }

        return total;
    }

    private void calculateValuesPart2(int num, Set<Integer> values) {
        for (Operation operation : this.operations) {
            int answer = operation.execute(num);

            if (answer < 10000 && !values.contains(answer)) {
                values.add(answer);

                calculateValuesPart2(answer, values);
            }
        }
    }

}
