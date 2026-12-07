package com.github.stevecalder.adventofcode2026.puzzles.day7;

import java.util.Map;

public class BetweenLocation implements Location {

    private String id;
    private String id1;
    private String id2;
    private Map<String, Location> locationMap;
    private Map<String, String> aliasMap;

    private Coords coords = null;

    public BetweenLocation(String id, String id1, String id2, Map<String, Location> locationMap,
            Map<String, String> aliasMap) {
        this.id = id;
        this.id1 = id1;
        this.id2 = id2;
        this.locationMap = locationMap;
        this.aliasMap = aliasMap;
    }

    @Override
    public Coords getCoords() {
        if (this.coords != null) {
            return coords;
        }

        Coords coords1;

        if (this.locationMap.containsKey(this.id1)) {
            coords1 = this.locationMap.get(this.id1).getCoords();
        } else {
            coords1 = this.locationMap.get(this.aliasMap.get(this.id1)).getCoords();
            this.locationMap.put(this.id1, new AtLocation(this.id1, coords1));
        }

        Coords coords2;

        if (this.locationMap.containsKey(this.id2)) {
            coords2 = this.locationMap.get(this.id2).getCoords();
        } else {
            coords2 = this.locationMap.get(this.aliasMap.get(this.id2)).getCoords();
            this.locationMap.put(this.id2, new AtLocation(this.id2, coords2));
        }

        int x = (coords1.x() + coords2.x()) / 2;
        int y = (coords1.y() + coords2.y()) / 2;

        this.coords = new Coords(x, y);

        return this.coords;
    }

}
