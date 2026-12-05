package com.github.stevecalder.adventofcode2026.puzzles.day5;

public class DivideOperation implements Operation {

    private int divideValue;

    public DivideOperation(int divideValue) {
        this.divideValue = divideValue;
    }

    @Override
    public int execute(int input) {
        return input / this.divideValue;
    }

}
