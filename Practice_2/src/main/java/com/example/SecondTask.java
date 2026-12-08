package com.example;

public class SecondTask {

    /**
     * Проверяет, может ли ладья попасть с клетки from на клетку to за один ход.
     * Ладья ходит по горизонтали или вертикали.
     *
     * @param from начальная клетка в шахматной нотации (например, "h1")
     * @param to   конечная клетка
     * @return true если ход возможен
     */
    public static boolean rookCanMove(String from, String to) {
        int[] fromCoords = parseSquare(from);
        int[] toCoords = parseSquare(to);

        // Ладья ходит по одной горизонтали или одной вертикали
        return fromCoords[0] == toCoords[0] || fromCoords[1] == toCoords[1];
    }

    /**
     * Проверяет, может ли слон попасть с клетки from на клетку to за один ход.
     * Слон ходит по диагонали: |Δfile| == |Δrank|.
     */
    public static boolean bishopCanMove(String from, String to) {
        int[] fromCoords = parseSquare(from);
        int[] toCoords = parseSquare(to);

        int df = Math.abs(fromCoords[0] - toCoords[0]);
        int dr = Math.abs(fromCoords[1] - toCoords[1]);

        return df == dr && df > 0;
    }

    /**
     * Парсит шахматную клетку в координаты [file, rank].
     * file: a=1, b=2, ..., h=8
     * rank: 1..8
     */
    private static int[] parseSquare(String square) {
        if (square == null || square.length() != 2) {
            throw new IllegalArgumentException("Некорректная клетка: " + square);
        }
        char fileChar = Character.toLowerCase(square.charAt(0));
        char rankChar = square.charAt(1);

        if (fileChar < 'a' || fileChar > 'h' || rankChar < '1' || rankChar > '8') {
            throw new IllegalArgumentException("Некорректная клетка: " + square);
        }

        int file = fileChar - 'a' + 1;  // 1..8
        int rank = rankChar - '0';       // 1..8

        return new int[]{file, rank};
    }
}