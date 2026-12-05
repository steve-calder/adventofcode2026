package com.github.stevecalder.adventofcode2026.puzzles.day5;

public class MultiplyOperation implements Operation {

    private int multiplyValue;

    public MultiplyOperation(int multiplyValue) {
        this.multiplyValue = multiplyValue;
    }

    @Override
    public int execute(int input) {
        return input * this.multiplyValue;
    }

}
