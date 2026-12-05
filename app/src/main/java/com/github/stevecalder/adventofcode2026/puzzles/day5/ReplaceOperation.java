package com.github.stevecalder.adventofcode2026.puzzles.day5;

public class ReplaceOperation implements Operation {

    private int findValue;
    private int replaceValue;

    public ReplaceOperation(int findValue, int replaceValue) {
        this.findValue = findValue;
        this.replaceValue = replaceValue;
    }

    @Override
    public int execute(int input) {
        String inputString = String.valueOf(input);
        inputString = inputString.replaceAll("" + findValue, "" + replaceValue);

        return Integer.parseInt(inputString);
    }

}
