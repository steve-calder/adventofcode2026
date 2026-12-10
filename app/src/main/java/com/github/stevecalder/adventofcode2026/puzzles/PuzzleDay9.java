package com.github.stevecalder.adventofcode2026.puzzles;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

import com.github.stevecalder.adventofcode2026.util.InputUtil;

public class PuzzleDay9 extends Puzzle {
    private List<String> input;

    private Set<Character> topBits = Set.of('|', 'F', '7');
    private Set<Character> bottomBits = Set.of('|', 'J', 'L');
    private Set<Character> leftBits = Set.of('-', 'F', 'L');
    private Set<Character> rightBits = Set.of('-', 'J', '7');

    public PuzzleDay9(InputUtil inputUtil) throws IOException, InterruptedException {
        super(9, inputUtil);

        input = inputUtil.getInput("9");
    }

    @Override
    public Object part1() {
        char[][] board = init();

        boolean fixed = false;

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

        for (int x = 0; x < 10; x++) {
            for (int r = 0; r < board.length; r++) {
                for (int c = 0; c < board[0].length; c++) {
                    if (board[r][c] != '.') {
                        if (possibilitiesMap.containsKey(key(r, c))) {
                            possibilitiesMap.remove(key(r, c));
                        }
                        continue;
                    }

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

                    Set<Character> possiblePieces;

                    if (possibilitiesMap.containsKey(key(r, c))) {
                        possiblePieces = possibilitiesMap.get(key(r, c));
                        Set<Character> newPossiblePieces = new HashSet<>();

                        for (char piece : possiblePieces) {
                            Set<Character> up = possibilitiesMap.get(key(r - 1, c));
                            Set<Character> down = possibilitiesMap.get(key(r + 1, c));
                            Set<Character> left = possibilitiesMap.get(key(r, c - 1));
                            Set<Character> right = possibilitiesMap.get(key(r, c + 1));

                            switch (piece) {
                            case '|':
                                if (board[r - 1][c] == '|' || board[r - 1][c] == '7' || board[r - 1][c] == 'F' || (up != null && (up.contains('|') || up.contains('7') || up.contains('F')))) {
                                    if (board[r + 1][c] == '|' || board[r + 1][c] == 'L' || board[r + 1][c] == 'J' || (down != null && (down.contains('|') || down.contains('L') || down.contains('J')))) {
                                        if (c == 0 || board[r][c - 1] == '|' || board[r][c - 1] == '7' || board[r][c - 1] == 'J' || board[r][c - 1] == '#' || (left != null && (left.contains('|') || left.contains('7') || left.contains('J')))) {
                                            if (c == board[r].length - 1 || board[r][c + 1] == '|' || board[r][c + 1] == 'F' || board[r][c + 1] == 'L' || board[r][c + 1] == '#' || (right != null && (right.contains('|') || right.contains('F') || right.contains('L')))) {
                                                newPossiblePieces.add(piece);
                                            }
                                        }
                                    }
                                }
                                break;
                            case '-':
                                if (board[r][c - 1] == '-' || board[r][c - 1] == 'L' || board[r][c - 1] == 'F' || (left != null && (left.contains('-') || left.contains('L') || left.contains('F')))) {
                                    if (board[r][c + 1] == '-' || board[r][c + 1] == '7' || board[r][c + 1] == 'J' || (right != null && (right.contains('-') || right.contains('7') || right.contains('J')))) {
                                        if (r == 0 || board[r - 1][c] == '-' || board[r - 1][c] == 'J' || board[r - 1][c] == 'L' || board[r - 1][c] == '#' || (up != null && (up.contains('-') || up.contains('J') || up.contains('L')))) {
                                            if (r == board.length - 1 || board[r + 1][c] == '-' || board[r + 1][c] == 'F' || board[r + 1][c] == '7' || board[r + 1][c] == '#' || (down != null && (down.contains('-') || down.contains('F') || down.contains('7')))) {
                                                newPossiblePieces.add(piece);
                                            }
                                        }
                                    }
                                }
                                break;
                            case 'F':
                                if (board[r + 1][c] == '|' || board[r + 1][c] == 'L' || board[r + 1][c] == 'J' || (down != null && (down.contains('|') || down.contains('L') || down.contains('J')))) {
                                    if (board[r][c + 1] == '-' || board[r][c + 1] == '7' || board[r][c + 1] == 'J' || (right != null && (right.contains('-') || right.contains('7') || right.contains('J')))) {
                                        if (r == 0 || board[r - 1][c] == '-' || board[r - 1][c] == 'J' || board[r - 1][c] == 'L' || board[r - 1][c] == '#' || (up != null && (up.contains('-') || up.contains('J') || up.contains('L')))) {
                                            if (c == 0 || board[r][c - 1] == '|' || board[r][c - 1] == '7' || board[r][c - 1] == 'J' || board[r][c - 1] == '#' || (left != null && (left.contains('|') || left.contains('7') || left.contains('J')))) {
                                                newPossiblePieces.add(piece);
                                            }
                                        }
                                    }
                                }
                                break;
                            case '7':
                                if (board[r + 1][c] == '|' || board[r + 1][c] == 'L' || board[r + 1][c] == 'J' || (down != null && (down.contains('|') || down.contains('L') || down.contains('J')))) {
                                    if (board[r][c - 1] == '-' || board[r][c - 1] == 'L' || board[r][c - 1] == 'F' || (left != null && (left.contains('-') || left.contains('L') || left.contains('F')))) {
                                        if (r == 0 || board[r - 1][c] == '-' || board[r - 1][c] == 'J' || board[r - 1][c] == 'L' || board[r - 1][c] == '#' || (up != null && (up.contains('-') || up.contains('J') || up.contains('L')))) {
                                            if (c == board[r].length - 1 || board[r][c + 1] == '|' || board[r][c + 1] == 'F' || board[r][c + 1] == 'L' || board[r][c + 1] == '#' || (right != null && (right.contains('|') || right.contains('F') || right.contains('L')))) {
                                                newPossiblePieces.add(piece);
                                            }
                                        }
                                    }
                                }
                                break;
                            case 'L':
                                if (board[r - 1][c] == '|' || board[r - 1][c] == '7' || board[r - 1][c] == 'F' || (up != null && (up.contains('|') || up.contains('7') || up.contains('F')))) {
                                    if (board[r][c + 1] == '-' || board[r][c + 1] == '7' || board[r][c + 1] == 'J' || (right != null && (right.contains('-') || right.contains('7') || right.contains('J')))) {
                                        if (r == board.length - 1 || board[r + 1][c] == '-' || board[r + 1][c] == 'F' || board[r + 1][c] == '7' || board[r + 1][c] == '#' || (down != null && (down.contains('-') || down.contains('F') || down.contains('7')))) {
                                            if (c == 0 || board[r][c - 1] == '|' || board[r][c - 1] == '7' || board[r][c - 1] == 'J' || board[r][c - 1] == '#' || (left != null && (left.contains('|') || left.contains('7') || left.contains('J')))) {
                                                newPossiblePieces.add(piece);
                                            }
                                        }
                                    }
                                }
                                break;
                            case 'J':
                                if (board[r - 1][c] == '|' || board[r - 1][c] == '7' || board[r - 1][c] == 'F' || (up != null && (up.contains('|') || up.contains('7') || up.contains('F')))) {
                                    if (board[r][c - 1] == '-' || board[r][c - 1] == 'L' || board[r][c - 1] == 'F' || (left != null && (left.contains('-') || left.contains('L') || left.contains('F')))) {
                                        if (r == board.length - 1 || board[r + 1][c] == '-' || board[r + 1][c] == 'F' || board[r + 1][c] == '7' || board[r + 1][c] == '#' || (down != null && (down.contains('-') || down.contains('F') || down.contains('7')))) {
                                            if (c == board[r].length - 1 || board[r][c + 1] == '|' || board[r][c + 1] == 'F' || board[r][c + 1] == 'L' || board[r][c + 1] == '#' || (right != null && (right.contains('|') || right.contains('F') || right.contains('L')))) {
                                                newPossiblePieces.add(piece);
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                continue;
                            }
                        }

                        if (newPossiblePieces.size() == 0) {
                            System.out.println("wtf");
                        }

                        if (newPossiblePieces.size() == 1) {
                            Character piece = newPossiblePieces.iterator().next();
                            possibilitiesMap.remove(key(r, c));
                            board[r][c] = piece;
                        } else {
                            possibilitiesMap.put(key(r, c), newPossiblePieces);
                        }
                    } else {
                        possiblePieces = new HashSet<>(Set.of('|', '-', 'F', '7', 'L', 'J'));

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
            }
        }

        Set<String> visited = new HashSet<>();

        int startR = 0;
        int startC = 0;

        for (int i = 0; i < board[0].length; i++) {
            if (board[0][i] == 'F') {
                startC = i;
                break;
            }
        }

        board = solve(Integer.MAX_VALUE, Integer.MAX_VALUE, startR, startC, board, possibilitiesMap, visited, startR, startC);

        return countBoard(board);
    }

    private char[][] solve(int prevR, int prevC, int r, int c, char[][] board, Map<String, Set<Character>> possibilitiesMap, Set<String> visited, int startR, int startC) {
        // System.out.println("(" + r + "," + c + ")");
        // printBoard(board);

        if (r == startR && c == startC && validBoard(board)) {
            return board;
        }

        if (visited.contains(key(r, c))) {
            return null;
        }

        visited.add(key(r, c));

        char[][] retVal = null;

        board = Arrays.stream(board).map(char[]::clone).toArray(char[][]::new);
        char currentVal = board[r][c];

        switch (currentVal) {
        case '|':
            if (r - 1 == prevR) {
                retVal = solve(r, c, r + 1, c, board, possibilitiesMap, visited, startR, startC);
            } else if (r + 1 == prevR) {
                retVal = solve(r, c, r - 1, c, board, possibilitiesMap, visited, startR, startC);
            }
            break;
        case '-':
            if (c - 1 == prevC) {
                retVal = solve(r, c, r, c + 1, board, possibilitiesMap, visited, startR, startC);
            } else if (c + 1 == prevC) {
                retVal = solve(r, c, r, c - 1, board, possibilitiesMap, visited, startR, startC);
            }
            break;
        case 'F':
            if ((r == startR && c == startC) || r + 1 == prevR) {
                retVal = solve(r, c, r, c + 1, board, possibilitiesMap, visited, startR, startC);
            } else if (c + 1 == prevC) {
                retVal = solve(r, c, r + 1, c, board, possibilitiesMap, visited, startR, startC);
            }
            break;
        case '7':
            if (r + 1 == prevR) {
                retVal = solve(r, c, r, c - 1, board, possibilitiesMap, visited, startR, startC);
            } else if (c - 1 == prevC) {
                retVal = solve(r, c, r + 1, c, board, possibilitiesMap, visited, startR, startC);
            }
            break;
        case 'L':
            if (r - 1 == prevR) {
                retVal = solve(r, c, r, c + 1, board, possibilitiesMap, visited, startR, startC);
            } else if (c + 1 == prevC) {
                retVal = solve(r, c, r - 1, c, board, possibilitiesMap, visited, startR, startC);
            }
            break;
        case 'J':
            if (r - 1 == prevR) {
                retVal = solve(r, c, r, c - 1, board, possibilitiesMap, visited, startR, startC);
            } else if (c - 1 == prevC) {
                retVal = solve(r, c, r - 1, c, board, possibilitiesMap, visited, startR, startC);
            }
            break;
        case '.': {
            Set<Character> possibleCharacters = possibilitiesMap.get(key(r, c));

            for (char ch : possibleCharacters) {
                retVal = null;
                board[r][c] = ch;
                switch (ch) {
                case '|':
                    if (r - 1 == prevR && topBits.contains(board[r - 1][c])) {
                        retVal = solve(r, c, r + 1, c, board, possibilitiesMap, visited, startR, startC);
                    } else if (r + 1 == prevR && bottomBits.contains(board[r + 1][c])) {
                        retVal = solve(r, c, r - 1, c, board, possibilitiesMap, visited, startR, startC);
                    }
                    break;
                case '-':
                    if (c - 1 == prevC && leftBits.contains(board[r][c - 1])) {
                        retVal = solve(r, c, r, c + 1, board, possibilitiesMap, visited, startR, startC);
                    } else if (c + 1 == prevC && rightBits.contains(board[r][c + 1])) {
                        retVal = solve(r, c, r, c - 1, board, possibilitiesMap, visited, startR, startC);
                    }
                    break;
                case 'F':
                    if (r + 1 == prevR && bottomBits.contains(board[r + 1][c])) {
                        retVal = solve(r, c, r, c + 1, board, possibilitiesMap, visited, startR, startC);
                    } else if (c + 1 == prevC && rightBits.contains(board[r][c + 1])) {
                        retVal = solve(r, c, r + 1, c, board, possibilitiesMap, visited, startR, startC);
                    }
                    break;
                case '7':
                    if (r + 1 == prevR && bottomBits.contains(board[r + 1][c])) {
                        retVal = solve(r, c, r, c - 1, board, possibilitiesMap, visited, startR, startC);
                    } else if (c - 1 == prevC && leftBits.contains(board[r][c - 1])) {
                        retVal = solve(r, c, r + 1, c, board, possibilitiesMap, visited, startR, startC);
                    }
                    break;
                case 'L':
                    if (r - 1 == prevR && topBits.contains(board[r - 1][c])) {
                        retVal = solve(r, c, r, c + 1, board, possibilitiesMap, visited, startR, startC);
                    } else if (c + 1 == prevC && rightBits.contains(board[r][c + 1])) {
                        retVal = solve(r, c, r - 1, c, board, possibilitiesMap, visited, startR, startC);
                    }
                    break;
                case 'J':
                    if (r - 1 == prevR && topBits.contains(board[r - 1][c])) {
                        retVal = solve(r, c, r, c - 1, board, possibilitiesMap, visited, startR, startC);
                    } else if (c - 1 == prevC && leftBits.contains(board[r][c - 1])) {
                        retVal = solve(r, c, r - 1, c, board, possibilitiesMap, visited, startR, startC);
                    }
                    break;
                }

                if (retVal != null) {
                    visited.remove(key(r, c));
                    return retVal;
                }
            }

            visited.remove(key(r, c));
            return null;
        }
        default:
            return null;
        }

        visited.remove(key(r, c));
        return retVal;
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

    private boolean validBoard(char[][] board) {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (board[r][c] == '.') {
                    return false;
                }
            }
        }

        return true;
    }

    private void printBoard(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            String row = new String(board[i]);
            System.out.println(row);
        }

        System.out.println("--------------------------------");
    }

}
