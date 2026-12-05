package com.github.stevecalder.adventofcode2026.puzzles.day5;

public class AppendOperation implements Operation {

    private int appendValue;

    public AppendOperation(int appendValue) {
        this.appendValue = appendValue;
    }

    @Override
    public int execute(int input) {
        if (input == 0) {
            return this.appendValue;
        }

        return input * 10 + this.appendValue;
    }

}
