package com.github.stevecalder.adventofcode2026.puzzles;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.github.stevecalder.adventofcode2026.puzzles.day7.AtLocation;
import com.github.stevecalder.adventofcode2026.puzzles.day7.BetweenLocation;
import com.github.stevecalder.adventofcode2026.puzzles.day7.Coords;
import com.github.stevecalder.adventofcode2026.puzzles.day7.FromLocation;
import com.github.stevecalder.adventofcode2026.puzzles.day7.Location;
import com.github.stevecalder.adventofcode2026.util.InputUtil;

public class PuzzleDay7 extends Puzzle {
    private List<String> input;

    public PuzzleDay7(InputUtil inputUtil) throws IOException, InterruptedException {
        super(7, inputUtil);

        this.input = inputUtil.getInput("7");
    }

    @Override
    public Object part1() {
        Map<String, Location> locationMap = init();

        Coords shovel = locationMap.get("SHOVEL").getCoords();

        return "" + shovel.x() + "," + shovel.y();
    }

    @Override
    public Object part2() {

        Map<String, Location> locationMap = init();

        Coords shovel = locationMap.get("X").getCoords();

        return "" + shovel.x() + "," + shovel.y();
    }

    private Map<String, Location> init() {
        Map<String, Location> locationMap = new HashMap<>();

        Map<String, List<String>> aliasMap = new HashMap<>();
        Map<String, String> aliases = new HashMap<>();

        Pattern p = Pattern.compile("([A-Z]+) (.+)");
        for (String line : input) {
            Matcher matcher = p.matcher(line);
            matcher.find();

            String id = matcher.group(1);
            String inst = matcher.group(2);

            if (!aliasMap.containsKey(inst)) {
                aliasMap.put(inst, new ArrayList<>());
            }

            aliasMap.get(inst).add(id);

            if (aliasMap.get(inst).size() == 2) {
                aliases.put(aliasMap.get(inst).get(0), aliasMap.get(inst).get(1));
                aliases.put(aliasMap.get(inst).get(1), aliasMap.get(inst).get(0));
            }
        }

        Pattern atPattern = Pattern.compile("([A-Z]+) is at (\\d+),(\\d+)");
        Pattern betweenPattern = Pattern.compile("([A-Z]+) is between ([A-Z]+) and ([A-Z]+)");
        Pattern fromPattern = Pattern.compile("([A-Z]+) is ([\\+\\-]\\d+),([\\+\\-]\\d+) from ([A-Z]+)");

        for (String line : input) {
            if (atPattern.matcher(line).matches()) {
                Matcher matcher = atPattern.matcher(line);
                matcher.find();

                String id = matcher.group(1);
                int x = Integer.parseInt(matcher.group(2));
                int y = Integer.parseInt(matcher.group(3));

                locationMap.put(id, new AtLocation(id, new Coords(x, y)));
            } else if (betweenPattern.matcher(line).matches()) {
                Matcher matcher = betweenPattern.matcher(line);
                matcher.find();

                String id = matcher.group(1);
                String id1 = matcher.group(2);
                String id2 = matcher.group(3);

                locationMap.put(id, new BetweenLocation(id, id1, id2, locationMap, aliases));
            } else if (fromPattern.matcher(line).matches()) {
                Matcher matcher = fromPattern.matcher(line);
                matcher.find();

                String id = matcher.group(1);
                int xOffset = Integer.parseInt(matcher.group(2).replace("+", ""));
                int yOffset = Integer.parseInt(matcher.group(3).replace("+", ""));
                String offsetId = matcher.group(4);

                locationMap.put(id, new FromLocation(id, xOffset, yOffset, offsetId, locationMap, aliases));
            }
        }
        return locationMap;
    }

}
