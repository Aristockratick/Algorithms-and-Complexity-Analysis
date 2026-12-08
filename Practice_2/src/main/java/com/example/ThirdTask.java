package com.example;

import java.util.ArrayList;
import java.util.List;

public class ThirdTask {

    /**
     * Определяет, может ли слон взять фигуру на целевой клетке.
     *
     * @param bishop слон (например, "f1")
     * @param target цель (например, "b5")
     * @return true если есть угроза
     */
    public static boolean isThreat(String bishop, String target) {
        int[] b = parseSquare(bishop);
        int[] t = parseSquare(target);

        int df = Math.abs(b[0] - t[0]);
        int dr = Math.abs(b[1] - t[1]);

        return df == dr && df > 0;
    }

    /**
     * Определяет цвет клетки.
     * a1 — чёрная (традиционно).
     * Если (file + rank) чётное — чёрная, нечётное — белая.
     */
    public static String getSquareColor(String square) {
        int[] coords = parseSquare(square);
        int sum = coords[0] + coords[1];
        return (sum % 2 == 0) ? "black" : "white";
    }

    /**
     * Возвращает список всех доступных диагональных ходов слона.
     * Слон может идти в 4 направлениях, пока не упёрся в край доски.
     */
    public static List<String> getAvailableMoves(String bishop) {
        int[] pos = parseSquare(bishop);
        int file = pos[0];
        int rank = pos[1];

        List<String> moves = new ArrayList<>();

        // 4 диагональных направления: (+1,+1), (+1,-1), (-1,+1), (-1,-1)
        int[][] directions = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

        for (int[] dir : directions) {
            int f = file + dir[0];
            int r = rank + dir[1];

            while (f >= 1 && f <= 8 && r >= 1 && r <= 8) {
                moves.add(squareToString(f, r));
                f += dir[0];
                r += dir[1];
            }
        }

        return moves;
    }

    /**
     * Форматирует результат для задания 3.
     */
    public static String analyzeBishop(String bishop, String target) {
        StringBuilder sb = new StringBuilder();

        boolean threat = isThreat(bishop, target);
        sb.append("Слон: ").append(bishop).append(", Цель: ").append(target).append("\n");
        sb.append("Угроза: ").append(threat ? "есть" : "нет").append("\n");
        sb.append("Цвет клетки слона: ").append(getSquareColor(bishop)).append("\n");
        sb.append("Цвет клетки цели: ").append(getSquareColor(target)).append("\n");
        sb.append("Доступные ходы: ").append(getAvailableMoves(bishop)).append("\n");

        return sb.toString();
    }

    private static int[] parseSquare(String square) {
        if (square == null || square.length() != 2) {
            throw new IllegalArgumentException("Некорректная клетка: " + square);
        }
        char fileChar = Character.toLowerCase(square.charAt(0));
        char rankChar = square.charAt(1);

        if (fileChar < 'a' || fileChar > 'h' || rankChar < '1' || rankChar > '8') {
            throw new IllegalArgumentException("Некорректная клетка: " + square);
        }

        int file = fileChar - 'a' + 1;
        int rank = rankChar - '0';

        return new int[]{file, rank};
    }

    private static String squareToString(int file, int rank) {
        char fileChar = (char) ('a' + file - 1);
        return "" + fileChar + rank;
    }
}