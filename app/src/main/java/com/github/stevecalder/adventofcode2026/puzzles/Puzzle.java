package com.github.stevecalder.adventofcode2026.puzzles;

import com.github.stevecalder.adventofcode2026.util.InputUtil;

public abstract class Puzzle {
    protected final int day;
    protected final InputUtil inputUtil;

    protected Puzzle(int day, InputUtil inputUtil) {
        this.day = day;
        this.inputUtil = inputUtil;
    }

    public void Puzzle1() {
        System.out.println("Puzzle1 is not yet implemented for Day " + day);
    }

    public void Puzzle2() {
        System.out.println("Puzzle2 is not yet implemented for Day " + day);
    }
}
