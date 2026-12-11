package com.github.stevecalder.adventofcode2026.puzzles.day10;

import java.util.Objects;

public class Step {
    private int r;
    private int c;
    private int step;

    public Step(int r, int c, int step) {
        this.r = r;
        this.c = c;
        this.step = step;
    }

    public int getC() {
        return c;
    }

    public int getR() {
        return r;
    }

    public int getStep() {
        return step;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Step)) {
            return false;
        }
        Step other = (Step) obj;
        return r == other.r && c == other.c;
    }

    @Override
    public int hashCode() {
        return Objects.hash(r, c);
    }
}