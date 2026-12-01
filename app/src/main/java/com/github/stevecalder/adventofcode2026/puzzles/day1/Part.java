package com.github.stevecalder.adventofcode2026.puzzles.day1;

public class Part implements Comparable<Part> {
    private String partNumber;
    private int count;

    public Part(String partNumber) {
        this.partNumber = partNumber;
        this.count = 0;
    }

    public String getPartNumber() {
        return partNumber;
    }

    public Integer getPartNumberAsInteger() {
        return Integer.parseInt(partNumber);
    }

    public int getCount() {
        return count;
    }

    public void incrementCount() {
        count++;
    }

    @Override
    public int compareTo(Part part) {
        return Integer.compare(count, part.getCount());
    }
}
