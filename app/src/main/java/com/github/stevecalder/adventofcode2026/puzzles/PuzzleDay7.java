package com.github.stevecalder.adventofcode2026.puzzles;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.github.stevecalder.adventofcode2026.puzzles.day7.AtLocation;
import com.github.stevecalder.adventofcode2026.puzzles.day7.BetweenLocation;
import com.github.stevecalder.adventofcode2026.puzzles.day7.Coords;
import com.github.stevecalder.adventofcode2026.puzzles.day7.FromLocation;
import com.github.stevecalder.adventofcode2026.puzzles.day7.Location;
import com.github.stevecalder.adventofcode2026.util.InputUtil;
import com.microsoft.z3.*;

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

    @SuppressWarnings("unchecked")
    @Override
    public Object part2() {

        try (Context ctx = new Context()) {
            Solver xSolver = ctx.mkSolver();
            Solver ySolver = ctx.mkSolver();

            Pattern atPattern = Pattern.compile("([A-Z]+) is at (\\d+),(\\d+)");
            Pattern betweenPattern = Pattern.compile("([A-Z]+) is between ([A-Z]+) and ([A-Z]+)");
            Pattern fromPattern = Pattern.compile("([A-Z]+) is ([\\+\\-]\\d+),([\\+\\-]\\d+) from ([A-Z]+)");

            Map<String, RealExpr> variableMap = new HashMap<>();

            for (String line : input) {
                if (atPattern.matcher(line).matches()) {
                    Matcher matcher = atPattern.matcher(line);
                    matcher.find();

                    String id = matcher.group(1);
                    int x = Integer.parseInt(matcher.group(2));
                    int y = Integer.parseInt(matcher.group(3));

                    if (!variableMap.containsKey(id + "_x")) {
                        variableMap.put(id + "_x", ctx.mkRealConst(id + "_x"));
                    }
                    if (!variableMap.containsKey(id + "_y")) {
                        variableMap.put(id + "_y", ctx.mkRealConst(id + "_y"));
                    }

                    RealExpr xVar = variableMap.get(id + "_x");
                    RealExpr yVar = variableMap.get(id + "_y");

                    xSolver.add(ctx.mkEq(xVar, ctx.mkReal(x)));
                    ySolver.add(ctx.mkEq(yVar, ctx.mkReal(y)));

                } else if (betweenPattern.matcher(line).matches()) {
                    Matcher matcher = betweenPattern.matcher(line);
                    matcher.find();

                    String id = matcher.group(1);
                    String id1 = matcher.group(2);
                    String id2 = matcher.group(3);

                    if (!variableMap.containsKey(id + "_x")) {
                        variableMap.put(id + "_x", ctx.mkRealConst(id + "_x"));
                    }
                    if (!variableMap.containsKey(id + "_y")) {
                        variableMap.put(id + "_y", ctx.mkRealConst(id + "_y"));
                    }
                    if (!variableMap.containsKey(id1 + "_x")) {
                        variableMap.put(id1 + "_x", ctx.mkRealConst(id1 + "_x"));
                    }
                    if (!variableMap.containsKey(id1 + "_y")) {
                        variableMap.put(id1 + "_y", ctx.mkRealConst(id1 + "_y"));
                    }
                    if (!variableMap.containsKey(id2 + "_x")) {
                        variableMap.put(id2 + "_x", ctx.mkRealConst(id2 + "_x"));
                    }
                    if (!variableMap.containsKey(id2 + "_y")) {
                        variableMap.put(id2 + "_y", ctx.mkRealConst(id2 + "_y"));
                    }

                    RealExpr xVar = variableMap.get(id + "_x");
                    RealExpr yVar = variableMap.get(id + "_y");
                    RealExpr xVar1 = variableMap.get(id1 + "_x");
                    RealExpr yVar1 = variableMap.get(id1 + "_y");
                    RealExpr xVar2 = variableMap.get(id2 + "_x");
                    RealExpr yVar2 = variableMap.get(id2 + "_y");

                    BoolExpr eq1 = ctx.mkEq(ctx.mkAdd(xVar1, xVar2), ctx.mkMul(ctx.mkReal(2), xVar));
                    BoolExpr eq2 = ctx.mkEq(ctx.mkAdd(yVar1, yVar2), ctx.mkMul(ctx.mkReal(2), yVar));

                    xSolver.add(eq1);
                    ySolver.add(eq2);
                } else if (fromPattern.matcher(line).matches()) {
                    Matcher matcher = fromPattern.matcher(line);
                    matcher.find();

                    String id = matcher.group(1);
                    int xOffset = Integer.parseInt(matcher.group(2).replace("+", ""));
                    int yOffset = Integer.parseInt(matcher.group(3).replace("+", ""));
                    String offsetId = matcher.group(4);

                    if (!variableMap.containsKey(id + "_x")) {
                        variableMap.put(id + "_x", ctx.mkRealConst(id + "_x"));
                    }
                    if (!variableMap.containsKey(id + "_y")) {
                        variableMap.put(id + "_y", ctx.mkRealConst(id + "_y"));
                    }
                    if (!variableMap.containsKey(offsetId + "_x")) {
                        variableMap.put(offsetId + "_x", ctx.mkRealConst(offsetId + "_x"));
                    }
                    if (!variableMap.containsKey(offsetId + "_y")) {
                        variableMap.put(offsetId + "_y", ctx.mkRealConst(offsetId + "_y"));
                    }

                    RealExpr xVar = variableMap.get(id + "_x");
                    RealExpr yVar = variableMap.get(id + "_y");
                    RealExpr xOffsetVar = variableMap.get(offsetId + "_x");
                    RealExpr yOffsetVar = variableMap.get(offsetId + "_y");

                    xSolver.add(ctx.mkEq(xVar, ctx.mkAdd(xOffsetVar, ctx.mkReal(xOffset))));
                    ySolver.add(ctx.mkEq(yVar, ctx.mkAdd(yOffsetVar, ctx.mkReal(yOffset))));
                }
            }

            if (xSolver.check() == Status.SATISFIABLE && ySolver.check() == Status.SATISFIABLE) {
                Model xModel = xSolver.getModel();
                Model yModel = ySolver.getModel();

                RealExpr xVar = variableMap.get("X_x");
                RealExpr yVar = variableMap.get("X_y");

                RatNum xValue = (RatNum) xModel.evaluate(xVar, false);
                RatNum yValue = (RatNum) yModel.evaluate(yVar, false);

                return "" + xValue + "," + yValue;
            } else {
                return "No solution found.";
            }
        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }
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
