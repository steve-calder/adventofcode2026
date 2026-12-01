package com.github.stevecalder.adventofcode2026.puzzles;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.github.stevecalder.adventofcode2026.puzzles.day1.Part;
import com.github.stevecalder.adventofcode2026.util.InputUtil;

public class PuzzleDay1 extends Puzzle {
    private List<Part> partsCollection;

    public PuzzleDay1(InputUtil inputUtil) throws IOException, InterruptedException {
        super(1, inputUtil);

        List<String> input = inputUtil.getInput("1");

        Map<String, Part> parts = new HashMap<>();

        for (String partId : input) {
            if (!parts.containsKey(partId)) {
                parts.put(partId, new Part(partId));
            }

            parts.get(partId).incrementCount();
        }

        this.partsCollection = new ArrayList<>(parts.values());
        Collections.sort(this.partsCollection);
    }

    @Override
    public Object part1() {
        return partsCollection.get(partsCollection.size() - 1).getPartNumberAsInteger() *
                partsCollection.get(partsCollection.size() - 2).getPartNumberAsInteger() *
                partsCollection.get(partsCollection.size() - 3).getPartNumberAsInteger();
    }

    @Override
    public Object part2() {
        return partsCollection.get(0).getPartNumberAsInteger() *
                partsCollection.get(1).getPartNumberAsInteger() *
                partsCollection.get(2).getPartNumberAsInteger();
    }
}
