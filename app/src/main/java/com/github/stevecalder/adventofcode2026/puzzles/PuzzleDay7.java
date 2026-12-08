package com.github.stevecalder.adventofcode2026.puzzles;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.github.stevecalder.adventofcode2026.puzzles.day7.AtLocation;
import com.github.stevecalder.adventofcode2026.puzzles.day7.BetweenLocation;
import com.github.stevecalder.adventofcode2026.puzzles.day7.Coords;
import com.github.stevecalder.adventofcode2026.puzzles.day7.FromLocation;
import com.github.stevecalder.adventofcode2026.puzzles.day7.Location;
import com.github.stevecalder.adventofcode2026.util.InputUtil;
import com.google.common.graph.EndpointPair;
import com.google.common.graph.MutableValueGraph;
import com.google.common.graph.ValueGraph;
import com.google.common.graph.ValueGraphBuilder;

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

        MutableValueGraph<String, String> graph = ValueGraphBuilder.directed().build();
        Map<String, Coords> coordsMap = new HashMap<>();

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

                coordsMap.put(id, new Coords(x, y));
                graph.addNode(id);
            } else if (betweenPattern.matcher(line).matches()) {
                Matcher matcher = betweenPattern.matcher(line);
                matcher.find();

                String id = matcher.group(1);
                String id1 = matcher.group(2);
                String id2 = matcher.group(3);

                if (!coordsMap.containsKey(id)) {
                    coordsMap.put(id, null);
                }
                if (!coordsMap.containsKey(id1)) {
                    coordsMap.put(id1, null);
                }
                if (!coordsMap.containsKey(id2)) {
                    coordsMap.put(id2, null);
                }

                graph.putEdgeValue(id, id1, "between");
                graph.putEdgeValue(id, id2, "between");
            } else if (fromPattern.matcher(line).matches()) {
                Matcher matcher = fromPattern.matcher(line);
                matcher.find();

                String id = matcher.group(1);
                int xOffset = Integer.parseInt(matcher.group(2).replace("+", ""));
                int yOffset = Integer.parseInt(matcher.group(3).replace("+", ""));
                String offsetId = matcher.group(4);

                if (!coordsMap.containsKey(id)) {
                    coordsMap.put(id, null);
                }
                if (!coordsMap.containsKey(offsetId)) {
                    coordsMap.put(offsetId, null);
                }

                graph.putEdgeValue(id, offsetId, "" + xOffset + "," + yOffset + "");
            }
        }

        while (coordsMap.get("X") == null) {
            int numNulls = this.countNulls(coordsMap);
            System.out.println(numNulls);
            idLoop: for (String id : coordsMap.keySet()) {
                if (coordsMap.get(id) == null) {
                    Set<EndpointPair<String>> edges = graph.incidentEdges(id);
                    List<String> betweenNodes = new ArrayList<>();

                    for (EndpointPair<String> edge : edges) {
                        String val = graph.edgeValue(edge).get();

                        if (val.contains(",") && edge.nodeU().equals(id)
                                && coordsMap.get(edge.nodeV()) != null) {
                            String[] nums = val.split(",");
                            int x = coordsMap.get(edge.nodeV()).x() + Integer.parseInt(nums[0]);
                            int y = coordsMap.get(edge.nodeV()).y() + Integer.parseInt(nums[1]);

                            coordsMap.put(id, new Coords(x, y));
                            continue idLoop;
                        } else if (val.contains(",") && edge.nodeV().equals(id)
                                && coordsMap.get(edge.nodeU()) != null) {
                            String[] nums = val.split(",");
                            int x = coordsMap.get(edge.nodeU()).x() - Integer.parseInt(nums[0]);
                            int y = coordsMap.get(edge.nodeU()).y() - Integer.parseInt(nums[1]);

                            coordsMap.put(id, new Coords(x, y));
                        } else if (val.equals("between") && edge.nodeU().equals(id)) {
                            betweenNodes.add(edge.nodeV());
                        } else if (val.equals("between") && edge.nodeV().equals(id)
                                && coordsMap.get(edge.nodeU()) != null) {
                            String upstreamId = edge.nodeU();
                            Set<EndpointPair<String>> upstreamEdges = graph.incidentEdges(upstreamId);
                            for (EndpointPair<String> upstreamEdge : upstreamEdges) {
                                String otherId = upstreamEdge.nodeV();
                                if (otherId.equals(id)) {
                                    continue;
                                }

                                String upstreamVal = graph.edgeValue(edge).get();

                                if (upstreamVal.equals("between") && coordsMap.get(otherId) != null) {
                                    Coords upstreamCoords = coordsMap.get(upstreamId);
                                    Coords otherCoords = coordsMap.get(otherId);

                                    int x = (upstreamCoords.x() * 2) - otherCoords.x();
                                    int y = (upstreamCoords.y() * 2) - otherCoords.y();

                                    coordsMap.put(id, new Coords(x, y));
                                }
                            }
                        }
                    }

                    if (betweenNodes.size() == 2) {
                        if (coordsMap.get(betweenNodes.get(0)) != null && coordsMap.get(betweenNodes.get(1)) != null) {
                            int x = (coordsMap.get(betweenNodes.get(0)).x() + coordsMap.get(betweenNodes.get(1)).x())
                                    / 2;
                            int y = (coordsMap.get(betweenNodes.get(0)).y() + coordsMap.get(betweenNodes.get(1)).y())
                                    / 2;

                            coordsMap.put(id, new Coords(x, y));
                            continue idLoop;
                        }
                    } else if (betweenNodes.size() > 2) {
                        System.out.println("whhahht");
                    }
                }
            }
        }

        return 0;
    }

    public int countNulls(Map<String, Coords> coordsMap) {
        int i = 0;

        for (Entry<String, Coords> e : coordsMap.entrySet()) {
            if (e.getValue() == null) {
                i++;
            }
        }

        return i;
    }

    public static <N> String toDot(ValueGraph<N, ?> graph) {
        String graphType = graph.isDirected() ? "digraph" : "graph";
        String connector = graph.isDirected() ? " -> " : " -- ";
        StringBuilder sb = new StringBuilder(graphType).append(" G {\n");

        for (N node : graph.nodes()) {
            sb.append("  \"").append(escape(node)).append("\";\n");
        }
        for (EndpointPair<N> edge : graph.edges()) {
            sb.append("  \"")
                    .append(escape(edge.nodeU()))
                    .append("\"")
                    .append(connector)
                    .append("\"")
                    .append(escape(edge.nodeV()))
                    .append("\";\n");
        }
        return sb.append("}").toString();
    }

    private static String escape(Object obj) {
        return String.valueOf(obj).replace("\"", "\\\"");
    }

    private Map<String, Location> init() {
        Map<String, Location> locationMap = new HashMap<>();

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

                locationMap.put(id, new BetweenLocation(id, id1, id2, locationMap));
            } else if (fromPattern.matcher(line).matches()) {
                Matcher matcher = fromPattern.matcher(line);
                matcher.find();

                String id = matcher.group(1);
                int xOffset = Integer.parseInt(matcher.group(2).replace("+", ""));
                int yOffset = Integer.parseInt(matcher.group(3).replace("+", ""));
                String offsetId = matcher.group(4);

                locationMap.put(id, new FromLocation(id, xOffset, yOffset, offsetId, locationMap));
            }
        }
        return locationMap;
    }

}
