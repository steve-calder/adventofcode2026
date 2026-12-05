package com.github.stevecalder.adventofcode2026.puzzles.day5;

public class OctalOperation implements Operation {

    @Override
    public int execute(int input) {
        return Integer.parseInt(Integer.toOctalString(input));
    }

}
