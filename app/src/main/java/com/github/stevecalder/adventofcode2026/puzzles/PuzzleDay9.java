package com.github.stevecalder.adventofcode2026.puzzles;

import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.github.stevecalder.adventofcode2026.util.InputUtil;

public class PuzzleDay9 extends Puzzle {
    private List<String> input;

    public PuzzleDay9(InputUtil inputUtil) throws IOException, InterruptedException {
        super(9, inputUtil);

        input = inputUtil.getInput("9");
    }

    @Override
    public Object part1() {
        char[][] board = init();

        boolean fixed = false;

        Set<Character> topBits = Set.of('|', 'F', '7');
        Set<Character> bottomBits = Set.of('|', 'J', 'L');
        Set<Character> leftBits = Set.of('-', 'F', 'L');
        Set<Character> rightBits = Set.of('-', 'J', '7');

        do {
            fixed = false;

            for (int r = 0; r < board.length; r++) {
                for (int c = 0; c < board[0].length; c++) {
                    if (board[r][c] != '.') {
                        continue;
                    }

                    Set<Character> possiblePieces = new HashSet<>(Set.of('|', '-', 'F', '7', 'L', 'J'));

                    if (r - 1 >= 0 && r + 1 < board.length && topBits.contains(board[r - 1][c]) && bottomBits.contains(board[r + 1][c])) {
                        board[r][c] = '|';
                        fixed = true;
                        continue;
                    }

                    if (c - 1 >= 0 && c + 1 < board[r].length && leftBits.contains(board[r][c - 1]) && rightBits.contains(board[r][c + 1])) {
                        board[r][c] = '-';
                        fixed = true;
                        continue;
                    }

                    if (c - 1 >= 0 && r - 1 >= 0 && leftBits.contains(board[r][c - 1]) && topBits.contains(board[r - 1][c])) {
                        board[r][c] = 'J';
                        fixed = true;
                        continue;
                    }

                    if (c - 1 >= 0 && r + 1 < board.length && leftBits.contains(board[r][c - 1]) && bottomBits.contains(board[r + 1][c])) {
                        board[r][c] = '7';
                        fixed = true;
                        continue;
                    }

                    if (c + 1 < board[r].length && r + 1 < board.length && rightBits.contains(board[r][c + 1]) && bottomBits.contains(board[r + 1][c])) {
                        board[r][c] = 'F';
                        fixed = true;
                        continue;
                    }

                    if (c + 1 < board[r].length && r - 1 >= 0 && rightBits.contains(board[r][c + 1]) && topBits.contains(board[r - 1][c])) {
                        board[r][c] = 'L';
                        fixed = true;
                        continue;
                    }

                    if (r - 1 < 0 || board[r - 1][c] == '#' || board[r - 1][c] == 'L' || board[r - 1][c] == 'J' || board[r - 1][c] == '-') {
                        possiblePieces.remove('|');
                        possiblePieces.remove('L');
                        possiblePieces.remove('J');
                    }

                    if (c - 1 < 0 || board[r][c - 1] == '#' || board[r][c - 1] == '|' || board[r][c - 1] == '7' || board[r][c - 1] == 'J') {
                        possiblePieces.remove('-');
                        possiblePieces.remove('7');
                        possiblePieces.remove('J');
                    }

                    if (r + 1 >= board.length || board[r + 1][c] == '#' || board[r + 1][c] == 'F' || board[r + 1][c] == '7' || board[r + 1][c] == '-') {
                        possiblePieces.remove('|');
                        possiblePieces.remove('F');
                        possiblePieces.remove('7');
                    }

                    if (c + 1 >= board[r].length || board[r][c + 1] == '#' || board[r][c + 1] == '|' || board[r][c + 1] == 'F' || board[r][c + 1] == 'L') {
                        possiblePieces.remove('-');
                        possiblePieces.remove('F');
                        possiblePieces.remove('L');
                    }

                    if (possiblePieces.size() == 1) {
                        Character piece = possiblePieces.iterator().next();
                        board[r][c] = piece;
                        fixed = true;
                    }
                }
            }
        } while (fixed);

        return countBoard(board);
    }

    @Override
    public Object part2() {
        char[][] board = init();

        Set<Character> topBits = Set.of('|', 'F', '7');
        Set<Character> bottomBits = Set.of('|', 'J', 'L');
        Set<Character> leftBits = Set.of('-', 'F', 'L');
        Set<Character> rightBits = Set.of('-', 'J', '7');

        Map<String, Set<Character>> possibilitiesMap = new HashMap<>();

        do {
            for (int r = 0; r < board.length; r++) {
                for (int c = 0; c < board[0].length; c++) {
                    if (board[r][c] != '.') {
                        if (possibilitiesMap.containsKey(key(r, c))) {
                            possibilitiesMap.remove(key(r, c));
                        }
                        continue;
                    }

                    Set<Character> possiblePieces = new HashSet<>(Set.of('|', '-', 'F', '7', 'L', 'J'));

                    if (r - 1 >= 0 && r + 1 < board.length && topBits.contains(board[r - 1][c]) && bottomBits.contains(board[r + 1][c])) {
                        board[r][c] = '|';
                        continue;
                    }

                    if (c - 1 >= 0 && c + 1 < board[r].length && leftBits.contains(board[r][c - 1]) && rightBits.contains(board[r][c + 1])) {
                        board[r][c] = '-';
                        continue;
                    }

                    if (c - 1 >= 0 && r - 1 >= 0 && leftBits.contains(board[r][c - 1]) && topBits.contains(board[r - 1][c])) {
                        board[r][c] = 'J';
                        continue;
                    }

                    if (c - 1 >= 0 && r + 1 < board.length && leftBits.contains(board[r][c - 1]) && bottomBits.contains(board[r + 1][c])) {
                        board[r][c] = '7';
                        continue;
                    }

                    if (c + 1 < board[r].length && r + 1 < board.length && rightBits.contains(board[r][c + 1]) && bottomBits.contains(board[r + 1][c])) {
                        board[r][c] = 'F';
                        continue;
                    }

                    if (c + 1 < board[r].length && r - 1 >= 0 && rightBits.contains(board[r][c + 1]) && topBits.contains(board[r - 1][c])) {
                        board[r][c] = 'L';
                        continue;
                    }

                    if (r - 1 < 0 || board[r - 1][c] == '#' || board[r - 1][c] == 'L' || board[r - 1][c] == 'J' || board[r - 1][c] == '-') {
                        possiblePieces.remove('|');
                        possiblePieces.remove('L');
                        possiblePieces.remove('J');
                    }

                    if (c - 1 < 0 || board[r][c - 1] == '#' || board[r][c - 1] == '|' || board[r][c - 1] == '7' || board[r][c - 1] == 'J') {
                        possiblePieces.remove('-');
                        possiblePieces.remove('7');
                        possiblePieces.remove('J');
                    }

                    if (r + 1 >= board.length || board[r + 1][c] == '#' || board[r + 1][c] == 'F' || board[r + 1][c] == '7' || board[r + 1][c] == '-') {
                        possiblePieces.remove('|');
                        possiblePieces.remove('F');
                        possiblePieces.remove('7');
                    }

                    if (c + 1 >= board[r].length || board[r][c + 1] == '#' || board[r][c + 1] == '|' || board[r][c + 1] == 'F' || board[r][c + 1] == 'L') {
                        possiblePieces.remove('-');
                        possiblePieces.remove('F');
                        possiblePieces.remove('L');
                    }

                    if (possiblePieces.size() == 1) {
                        Character piece = possiblePieces.iterator().next();
                        board[r][c] = piece;
                    } else {
                        possibilitiesMap.put(key(r, c), possiblePieces);
                    }
                }
            }
        } while (possibilitiesMap.size() > 0);

        return countBoard(board);
    }

    private char[][] init() {
        char[][] board = new char[input.size()][input.get(0).length()];

        for (int r = 0; r < input.size(); r++) {
            String line = input.get(r);
            for (int c = 0; c < line.length(); c++) {
                board[r][c] = line.charAt(c);
            }
        }

        return board;
    }

    private long countBoard(char[][] board) {
        long total = 0;

        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                long element = 0;

                switch (board[r][c]) {
                case '|':
                    element = 2;
                    break;
                case '-':
                    element = 3;
                    break;
                case 'F':
                    element = 5;
                    break;
                case '7':
                    element = 7;
                    break;
                case 'L':
                    element = 11;
                    break;
                case 'J':
                    element = 13;
                    break;
                default:
                    continue;
                }

                element = (1 + r + (c * 1000)) * element;

                total += element;
            }
        }

        return total;
    }

    private String key(int r, int c) {
        return "" + r + "," + c;
    }

}
