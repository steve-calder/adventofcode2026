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

        int dotsLeft = countDots(board);

        do {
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
                        dotsLeft--;
                        continue;
                    }

                    if (c - 1 >= 0 && c + 1 < board[r].length && leftBits.contains(board[r][c - 1]) && rightBits.contains(board[r][c + 1])) {
                        board[r][c] = '-';
                        dotsLeft--;
                        continue;
                    }

                    if (c - 1 >= 0 && r - 1 >= 0 && leftBits.contains(board[r][c - 1]) && topBits.contains(board[r - 1][c])) {
                        board[r][c] = 'J';
                        dotsLeft--;
                        continue;
                    }

                    if (c - 1 >= 0 && r + 1 < board.length && leftBits.contains(board[r][c - 1]) && bottomBits.contains(board[r + 1][c])) {
                        board[r][c] = '7';
                        dotsLeft--;
                        continue;
                    }

                    if (c + 1 < board[r].length && r + 1 < board.length && rightBits.contains(board[r][c + 1]) && bottomBits.contains(board[r + 1][c])) {
                        board[r][c] = 'F';
                        dotsLeft--;
                        continue;
                    }

                    if (c + 1 < board[r].length && r - 1 >= 0 && rightBits.contains(board[r][c + 1]) && topBits.contains(board[r - 1][c])) {
                        board[r][c] = 'L';
                        dotsLeft--;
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

                        if (dotsLeft > 2) {
                            banClosingPieces(board, r, c, newPossiblePieces);
                        }

                        if (newPossiblePieces.size() == 0) {
                            System.out.println("wtf");
                        }

                        if (newPossiblePieces.size() == 1) {
                            Character piece = newPossiblePieces.iterator().next();
                            possibilitiesMap.remove(key(r, c));
                            board[r][c] = piece;
                            dotsLeft--;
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

                        if (dotsLeft > 2) {
                            banClosingPieces(board, r, c, possiblePieces);
                        }

                        if (possiblePieces.size() == 1) {
                            Character piece = possiblePieces.iterator().next();
                            board[r][c] = piece;
                            dotsLeft--;
                        } else {
                            possibilitiesMap.put(key(r, c), possiblePieces);
                        }
                    }
                }
            }
        } while (dotsLeft > 0);

        if (this.validBoard(board))
            return countBoard(board);

        throw new RuntimeException("didn't work");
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

    private int countDots(char[][] board) {
        int count = 0;

        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (board[r][c] == '.') {
                    count++;
                }
            }
        }

        return count;
    }

    private void banClosingPieces(char[][] board, int r, int c, Set<Character> pieces) {
        if (r - 1 >= 0 && topBits.contains(board[r - 1][c])) {
            banTowardEnd(otherEnd(board, r, c, -1, 0), r, c, pieces);
        }

        if (r + 1 < board.length && bottomBits.contains(board[r + 1][c])) {
            banTowardEnd(otherEnd(board, r, c, 1, 0), r, c, pieces);
        }

        if (c - 1 >= 0 && leftBits.contains(board[r][c - 1])) {
            banTowardEnd(otherEnd(board, r, c, 0, -1), r, c, pieces);
        }

        if (c + 1 < board[r].length && rightBits.contains(board[r][c + 1])) {
            banTowardEnd(otherEnd(board, r, c, 0, 1), r, c, pieces);
        }
    }

    private void banTowardEnd(String end, int r, int c, Set<Character> pieces) {
        if (end == null) {
            return;
        }

        if (end.equals(key(r - 1, c))) {
            pieces.remove('|');
            pieces.remove('L');
            pieces.remove('J');
        }

        if (end.equals(key(r + 1, c))) {
            pieces.remove('|');
            pieces.remove('F');
            pieces.remove('7');
        }

        if (end.equals(key(r, c - 1))) {
            pieces.remove('-');
            pieces.remove('7');
            pieces.remove('J');
        }

        if (end.equals(key(r, c + 1))) {
            pieces.remove('-');
            pieces.remove('F');
            pieces.remove('L');
        }
    }

    private String otherEnd(char[][] board, int r, int c, int dr, int dc) {
        int prevR = r;
        int prevC = c;
        int curR = r + dr;
        int curC = c + dc;

        while (board[curR][curC] != '.') {
            int exit1R;
            int exit1C;
            int exit2R;
            int exit2C;

            switch (board[curR][curC]) {
            case '|':
                exit1R = curR - 1;
                exit1C = curC;
                exit2R = curR + 1;
                exit2C = curC;
                break;
            case '-':
                exit1R = curR;
                exit1C = curC - 1;
                exit2R = curR;
                exit2C = curC + 1;
                break;
            case 'F':
                exit1R = curR;
                exit1C = curC + 1;
                exit2R = curR + 1;
                exit2C = curC;
                break;
            case '7':
                exit1R = curR;
                exit1C = curC - 1;
                exit2R = curR + 1;
                exit2C = curC;
                break;
            case 'L':
                exit1R = curR - 1;
                exit1C = curC;
                exit2R = curR;
                exit2C = curC + 1;
                break;
            case 'J':
                exit1R = curR - 1;
                exit1C = curC;
                exit2R = curR;
                exit2C = curC - 1;
                break;
            default:
                return null;
            }

            int nextR;
            int nextC;

            if (exit1R == prevR && exit1C == prevC) {
                nextR = exit2R;
                nextC = exit2C;
            } else if (exit2R == prevR && exit2C == prevC) {
                nextR = exit1R;
                nextC = exit1C;
            } else {
                return null;
            }

            if (nextR == r && nextC == c) {
                return null;
            }

            prevR = curR;
            prevC = curC;
            curR = nextR;
            curC = nextC;

            if (curR < 0 || curR >= board.length || curC < 0 || curC >= board[0].length) {
                return null;
            }
        }

        return key(curR, curC);
    }

}
