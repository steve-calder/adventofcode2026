package com.github.stevecalder.adventofcode2026.puzzles.day10;

import java.util.Arrays;
import java.util.List;

public class AStep implements Comparable<AStep> {
    private List<int[]> points;
    private int f;
    private int step;

    public AStep(List<int[]> points, int f, int step) {
        this.points = points;
        this.f = f + step;
        this.step = step;
    }

    public List<int[]> getPoints() {
        return points;
    }

    public int getStep() {
        return step;
    }

    public int getF() {
        return f;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof AStep)) {
            return false;
        }

        AStep other = (AStep) obj;
        if (this.getPoints().size() != other.getPoints().size()) {
            return false;
        }

        for (int i = 0; i < this.points.size(); i++) {
            if (!Arrays.equals(this.points.get(i), other.points.get(i))) {
                return false;
            }
        }

        return true;
    }

    @Override
    public int hashCode() {
        int result = 1;
        for (int[] point : points) {
            result = 31 * result + Arrays.hashCode(point);
        }
        return result;
    }

    @Override
    public int compareTo(AStep other) {
        if (this.f != other.getF()) {
            return Integer.compare(this.f, other.getF());
        }

        for (int i = 0; i < this.points.size(); i++) {
            if (this.points.get(i)[0] != other.getPoints().get(i)[0]) {
                return (this.points.get(i)[0]) - (other.getPoints().get(i)[0]);
            }

            if (this.points.get(i)[1] != other.getPoints().get(i)[1]) {
                return (this.points.get(i)[1]) - (other.getPoints().get(i)[1]);
            }
        }

        return 0;
    }
}
