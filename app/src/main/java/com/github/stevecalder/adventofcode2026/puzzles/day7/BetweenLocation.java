package com.github.stevecalder.adventofcode2026.puzzles.day7;

import java.util.Map;

public class BetweenLocation implements Location {

    @SuppressWarnings("unused")
    private String id;
    private String id1;
    private String id2;
    private Map<String, Location> locationMap;

    private Coords coords = null;

    public BetweenLocation(String id, String id1, String id2, Map<String, Location> locationMap) {
        this.id = id;
        this.id1 = id1;
        this.id2 = id2;
        this.locationMap = locationMap;
    }

    @Override
    public Coords getCoords() {
        if (this.coords != null) {
            return coords;
        }

        Coords coords1 = this.locationMap.get(this.id1).getCoords();
        Coords coords2 = this.locationMap.get(this.id2).getCoords();

        int x = (coords1.x() + coords2.x()) / 2;
        int y = (coords1.y() + coords2.y()) / 2;

        this.coords = new Coords(x, y);

        return this.coords;
    }

}
