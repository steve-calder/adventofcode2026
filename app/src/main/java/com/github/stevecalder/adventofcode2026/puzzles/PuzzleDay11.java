package com.github.stevecalder.adventofcode2026.puzzles;

import java.io.IOException;
import java.util.List;

import com.github.stevecalder.adventofcode2026.util.InputUtil;
import com.google.common.collect.DiscreteDomain;
import com.google.common.collect.Range;
import com.google.common.collect.RangeSet;
import com.google.common.collect.TreeRangeSet;

public class PuzzleDay11 extends Puzzle {

    private List<String> input;

    public PuzzleDay11(InputUtil inputUtil) throws IOException, InterruptedException {
        super(11, inputUtil);

        this.input = inputUtil.getInput("11");
    }

    @Override
    public Object part1() {
        long acc = 2026;

        for (String line : input) {
            String[] chunks = line.split(" ");

            if (line.contains("<")) {
                if (acc >= Long.parseLong(chunks[8])) {
                    continue;
                }
            }

            if (line.contains(">")) {
                if (acc <= Long.parseLong(chunks[8])) {
                    continue;
                }
            }

            if (line.contains("+")) {
                acc += Long.parseLong(chunks[4]);
            } else if (line.contains("-")) {
                acc = Long.parseLong(chunks[2]) - acc;
            }
        }

        return acc;
    }

    @Override
    public Object part2() {
        RangeSet<Long> ranges = TreeRangeSet.create();
        addClosed(ranges, 2026, 2026);

        for (int i = input.size() - 1; i >= 0; i--) {
            RangeSet<Long> newRanges = TreeRangeSet.create();
            String line = input.get(i);
            String[] chunks = line.split(" ");

            String operator = chunks[3];
            long operand = 0;
            if (operator.equals("+")) {
                operand = Long.parseLong(chunks[4]);
            } else {
                operand = Long.parseLong(chunks[2]);
            }

            char conditional = 'x';
            long conditionalValue = 0;
            if (line.contains("<") || line.contains(">")) {
                conditional = chunks[7].charAt(0);
                conditionalValue = Long.parseLong(chunks[8]);
            }

            for (Range<Long> range : ranges.asRanges()) {
                long lower = range.lowerEndpoint();
                long upper = range.upperEndpoint() - 1; // ranges are stored as [x, y)

                if (conditional == 'x') {
                    lower = doMath(operator, operand, lower);
                    upper = doMath(operator, operand, upper);

                    long l = Math.min(lower, upper);
                    long u = Math.max(lower, upper);

                    addClosed(newRanges, l, u);
                } else {
                    long conditionalLower = doMath(operator, operand, lower);
                    long conditionalUpper = doMath(operator, operand, upper);

                    long l = Math.min(conditionalLower, conditionalUpper);
                    long u = Math.max(conditionalLower, conditionalUpper);

                    conditionalLower = l;
                    conditionalUpper = u;

                    if (conditional == '<') {
                        // what happens when range straddles the condition
                        if (lower >= conditionalValue) {
                            addClosed(newRanges, lower, upper);
                        }

                        if (lower < conditionalValue && upper >= conditionalValue) {
                            addClosed(newRanges, conditionalValue, upper);
                        }

                        if (conditionalLower >= conditionalValue) {
                            continue;
                        }

                        // what happens when range straddles the condition
                        if (conditionalUpper < conditionalValue) {
                            addClosed(newRanges, conditionalLower, conditionalUpper);
                        }

                        if (conditionalLower < conditionalValue && conditionalUpper >= conditionalValue) {
                            addClosed(newRanges, conditionalLower, conditionalValue - 1);
                        }
                    } else {
                        if (upper <= conditionalValue) {
                            addClosed(newRanges, lower, upper);
                        }

                        if (upper > conditionalValue && lower <= conditionalValue) {
                            addClosed(newRanges, lower, conditionalValue);
                        }

                        if (conditionalUpper <= conditionalValue) {
                            continue;
                        }

                        if (conditionalLower > conditionalValue) {
                            addClosed(newRanges, conditionalLower, conditionalUpper);
                        }

                        if (conditionalUpper > conditionalValue && conditionalLower <= conditionalValue) {
                            addClosed(newRanges, conditionalValue + 1, conditionalUpper);
                        }
                    }
                }
            }

            ranges = newRanges;
        }

        long total = 0;
        for (Range<Long> range : ranges.asRanges()) {
            long lower = range.lowerEndpoint();
            long upper = range.upperEndpoint();

            total = total + (upper - lower);
        }

        return total;
    }

    private static final DiscreteDomain<Long> DOMAIN = DiscreteDomain.longs();

    static void addClosed(RangeSet<Long> set, long start, long end) {
        if (start <= end) {
            set.add(Range.closed(start, end).canonical(DOMAIN));
        }
    }

    static void removeClosed(RangeSet<Long> set, long start, long end) {
        if (start <= end) {
            set.remove(Range.closed(start, end).canonical(DOMAIN));
        }
    }

    static long doMath(String operator, long operand, long answer) {
        long retval = 0;

        if (operator.equals("+")) {
            retval = answer - operand;
        } else if (operator.equals("-")) {
            retval = operand - answer;
        }

        return retval;
    }

}
