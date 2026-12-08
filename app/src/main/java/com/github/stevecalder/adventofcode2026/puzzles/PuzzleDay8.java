package com.github.stevecalder.adventofcode2026.puzzles;

import java.io.IOException;
import java.util.List;

import org.apache.commons.math3.analysis.solvers.LaguerreSolver;
import org.apache.commons.math3.complex.Complex;

import com.github.stevecalder.adventofcode2026.util.InputUtil;

public class PuzzleDay8 extends Puzzle {
    private String seed;
    private int start;
    private int length;
    private int stringLength;

    public PuzzleDay8(InputUtil inputUtil) throws IOException, InterruptedException {
        super(8, inputUtil);

        List<String> input = inputUtil.getInput("8");
        this.seed = input.get(0).split(" ")[1];
        this.start = Integer.parseInt(input.get(1).split(" ")[2]);
        this.length = Integer.parseInt(input.get(2).split(" ")[2]);

        this.stringLength = this.start + this.length;
    }

    @Override
    public Object part1() {
        String s = this.seed;

        for (int i = 0; s.length() < stringLength; i++) {
            String sub = s.substring(i, 2 * i + 1);
            sub = new StringBuilder(sub).reverse().toString();
            s = s + sub;
        }

        return s.substring(this.start - 1, this.stringLength - 1);
    }

    @Override
    public Object part2() {
        // long actualStart = start + 100000000000000L;
        // long actualStringLength = length + actualStart;
        // String s = this.seed;

        // for (long i = 0; s.length() < actualStringLength; i++) {
        // String sub = s.substring(i, 2 * i + 1);
        // sub = new StringBuilder(sub).reverse().toString();
        // s = s + sub;

        // if (sub.startsWith(this.seed)) {
        // System.out.println("found the seed!");
        // }
        // }

        // return s.substring(this.start - 1, this.stringLength - 1);
        return 0;
    }

    public long triangularNumber(long l) {
        double[] coefficients = { 1.0, 1.0, -1 * l * 2 };
        LaguerreSolver solver = new LaguerreSolver();
        Complex[] roots = solver.solveAllComplex(coefficients, 0.0);

        for (Complex root : roots) {
            if (root.getReal() > 0) {
                return (long) Math.ceil(root.getReal());
            }
        }

        throw new RuntimeException("Triangular math failed!?!?!?!");
    }

}
