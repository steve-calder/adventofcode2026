package com.github.stevecalder.adventofcode2026.puzzles.day5;

public class BackspaceOperation implements Operation {

    @Override
    public int execute(int input) {
        if (input < 10) {
            return 0;
        }

        return input / 10;
    }

}
