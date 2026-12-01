package com.github.stevecalder.adventofcode2026.puzzles;

import com.github.stevecalder.adventofcode2026.util.InputUtil;

public abstract class Puzzle {
    protected final int day;
    protected final InputUtil inputUtil;

    protected Puzzle(int day, InputUtil inputUtil) {
        this.day = day;
        this.inputUtil = inputUtil;
    }

    public Object part1() {
        return "Part 1 is not yet implemented for Day " + day;
    }

    public Object part2() {
        return "Part 2 is not yet implemented for Day " + day;
    }

    public int getDay() {
        return this.day;
    }
}
