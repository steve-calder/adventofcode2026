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
        long actualStart = start + 100000000000000L;
        String s = this.seed;

        for (int i = 0; s.length() < this.length + this.seed.length(); i++) {
            String sub = s.substring(i, 2 * i + 1);
            sub = new StringBuilder(sub).reverse().toString();
            s = s + sub;
        }

        String password = "";
        for (int i = 0; i < length; i++) {
            long start = (actualStart - this.seed.length()) + i;
            while (true) {
                long upperTriangular = nearestUpperTriangular(start);
                long triangularNum = getTriangularNum(upperTriangular);

                long charPositionOffset = triangularNum - start;
                long charPosition = upperTriangular + charPositionOffset - this.seed.length();

                start = charPosition;

                if (charPosition + this.seed.length() - 1 < s.length()) {
                    password += s.charAt((int) (charPosition + this.seed.length() - 1));
                    break;
                }
            }
        }

        return password;

    }

    private long nearestUpperTriangular(long target) {
        return (long) Math.ceil((Math.sqrt(8L * target + 1L) - 1.0) / 2.0);
    }

    private long getTriangularNum(long n) {
        return (n * (n + 1L) / 2L);
    }

}
