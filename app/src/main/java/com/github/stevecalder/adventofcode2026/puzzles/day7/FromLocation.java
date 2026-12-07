package com.github.stevecalder.adventofcode2026.puzzles.day7;

import java.util.Map;

public class FromLocation implements Location {
    private String id;
    private int xOffset;
    private int yOffset;
    private String offsetId;
    private Map<String, Location> locationMap;
    private Map<String, String> aliasMap;

    private Coords coords = null;

    public FromLocation(String id, int xOffset, int yOffset, String offsetId, Map<String, Location> locationMap,
            Map<String, String> aliasMap) {
        this.id = id;
        this.xOffset = xOffset;
        this.yOffset = yOffset;
        this.offsetId = offsetId;
        this.locationMap = locationMap;
        this.aliasMap = aliasMap;
    }

    @Override
    public Coords getCoords() {
        if (coords != null) {
            return coords;
        }

        Coords offsetCoords;

        if (this.locationMap.containsKey(offsetId)) {
            offsetCoords = this.locationMap.get(offsetId).getCoords();
        } else {
            offsetCoords = this.locationMap.get(this.aliasMap.get(offsetId)).getCoords();
            this.locationMap.put(offsetId, new AtLocation(offsetId, offsetCoords));
        }

        int x = offsetCoords.x() + xOffset;
        int y = offsetCoords.y() + yOffset;

        this.coords = new Coords(x, y);

        return this.coords;
    }
}
