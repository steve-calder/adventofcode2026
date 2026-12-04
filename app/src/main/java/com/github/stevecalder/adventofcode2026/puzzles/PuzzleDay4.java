package com.github.stevecalder.adventofcode2026.puzzles;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.github.stevecalder.adventofcode2026.util.InputUtil;

public class PuzzleDay4 extends Puzzle {
    private List<String> input;

    public PuzzleDay4(InputUtil inputUtil) throws IOException, InterruptedException {
        super(4, inputUtil);

        this.input = inputUtil.getInput("4");
    }

    @Override
    public Object part1() {
        int total = 0;

        for (String line : input) {
            Map<Character, List<Integer>> characterIndexMap = IntStream.range(0, line.length()).boxed()
                    .collect(Collectors.groupingBy(line::charAt));

            characterIndexMap.remove('?');

            if (characterIndexMap.size() <= 1) {
                total++;
                continue;
            }

            int chunkLength = 2;

            while (chunkLength < line.length()) {
                boolean valid = true;

                setLoop: for (Map.Entry<Character, List<Integer>> entry : characterIndexMap.entrySet()) {
                    char c = entry.getKey();
                    List<Integer> indices = entry.getValue();

                    for (int idx : indices) {
                        int cIdx = idx % chunkLength;

                        while (cIdx < line.length()) {
                            if (line.charAt(cIdx) != c && line.charAt(cIdx) != '?') {
                                valid = false;
                                break setLoop;
                            }

                            cIdx += chunkLength;
                        }
                    }
                }

                if (valid) {
                    break;
                }

                chunkLength++;
            }

            total += chunkLength;
        }

        return total;
    }

    @Override
    public Object part2() {
        String line = String.join("", input);

        Map<Character, List<Integer>> characterIndexMap = IntStream.range(0, line.length()).boxed()
                .collect(Collectors.groupingBy(line::charAt));

        characterIndexMap.remove('?');

        int chunkLength = characterIndexMap.size();

        while (chunkLength < line.length()) {
            boolean valid = true;

            setLoop: for (Map.Entry<Character, List<Integer>> entry : characterIndexMap.entrySet()) {
                char c = entry.getKey();
                List<Integer> indices = entry.getValue();

                for (int idx : indices) {
                    int cIdx = idx % chunkLength;

                    while (cIdx < line.length()) {
                        if (line.charAt(cIdx) != c && line.charAt(cIdx) != '?') {
                            valid = false;
                            break setLoop;
                        }

                        cIdx += chunkLength;
                    }
                }
            }

            if (valid) {
                break;
            }

            chunkLength++;
        }

        return chunkLength;
    }

}
