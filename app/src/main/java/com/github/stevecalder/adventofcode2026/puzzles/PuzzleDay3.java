package com.github.stevecalder.adventofcode2026.puzzles;

import java.io.IOException;
import java.util.List;

import com.github.stevecalder.adventofcode2026.util.InputUtil;

public class PuzzleDay3 extends Puzzle {
    private List<String> input;
    private char[][] map;
    private int mapWidth;

    public PuzzleDay3(InputUtil inputUtil) throws IOException, InterruptedException {
        super(3, inputUtil);

        this.input = inputUtil.getInput("3");
        this.mapWidth = input.get(0).length();

        this.map = new char[input.size()][this.mapWidth];
        for (int i = 0; i < input.size(); i++) {
            String line = input.get(i);
            for (int j = 0; j < line.length(); j++) {
                this.map[i][j] = line.charAt(j);
            }
        }
    }

    @Override
    public Object part1() {
        int squareCount = 0;

        for (int squareSize = 1; squareSize < this.mapWidth; squareSize++) {
            for (int i = 0; i < this.map.length - squareSize; i++) {
                for (int j = 0; j < this.map.length - squareSize; j++) {
                    if (this.map[j][i] == '#'
                            && this.map[j + squareSize][i] == '#'
                            && this.map[j][i + squareSize] == '#'
                            && this.map[j + squareSize][i + squareSize] == '#') {
                        squareCount++;
                    }
                }
            }
        }

        return squareCount;
    }

    @Override
    public Object part2() {
        int squareCount = 0;

        for (int squareSize = 1; squareSize < this.mapWidth; squareSize++) {
            for (int i = 0; i < this.map.length - squareSize; i++) {
                for (int j = 0; j < this.map.length - squareSize; j++) {
                    for (int rotation = 0; rotation < squareSize; rotation++) {
                        if (this.map[j + rotation][i] == '#'
                                && this.map[j + squareSize][i + rotation] == '#'
                                && this.map[j][i + squareSize - rotation] == '#'
                                && this.map[j + squareSize - rotation][i + squareSize] == '#') {
                            squareCount++;
                        }
                    }
                }
            }
        }

        return squareCount;
    }

}
