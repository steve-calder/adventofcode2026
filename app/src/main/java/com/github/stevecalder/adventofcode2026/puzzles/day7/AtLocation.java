package com.github.stevecalder.adventofcode2026.puzzles.day7;

public class AtLocation implements Location {
    @SuppressWarnings("unused")
    private String id;
    private Coords coords;

    public AtLocation(String id, Coords coords) {
        this.id = id;
        this.coords = coords;
    }

    @Override
    public Coords getCoords() {
        return this.coords;
    }

}
