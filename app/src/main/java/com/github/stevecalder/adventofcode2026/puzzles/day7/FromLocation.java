package com.github.stevecalder.adventofcode2026.puzzles.day7;

import java.util.Map;

public class FromLocation implements Location {
    @SuppressWarnings("unused")
    private String id;
    private int xOffset;
    private int yOffset;
    private String offsetId;
    private Map<String, Location> locationMap;

    private Coords coords = null;

    public FromLocation(String id, int xOffset, int yOffset, String offsetId, Map<String, Location> locationMap) {
        this.id = id;
        this.xOffset = xOffset;
        this.yOffset = yOffset;
        this.offsetId = offsetId;
        this.locationMap = locationMap;
    }

    @Override
    public Coords getCoords() {
        if (coords != null) {
            return coords;
        }

        Coords offsetCoords = this.locationMap.get(offsetId).getCoords();

        int x = offsetCoords.x() + xOffset;
        int y = offsetCoords.y() + yOffset;

        this.coords = new Coords(x, y);

        return this.coords;
    }
}
