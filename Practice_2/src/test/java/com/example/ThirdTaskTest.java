package com.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ThirdTaskTest {

    // ===== Угроза =====

    @Test
    void isThreat_exampleFromTask() {
        // слон f1, цель b5: угроза есть
        // f1=(6,1), b5=(2,5). |6-2|=4, |1-5|=4. Диагональ.
        assertTrue(ThirdTask.isThreat("f1", "b5"));
    }

    @Test
    void isThreat_noThreat() {
        // слон f1, цель a2: нет угрозы
        // f1=(6,1), a2=(1,2). |6-1|=5, |1-2|=1. Не диагональ.
        assertFalse(ThirdTask.isThreat("f1", "a2"));
    }

    @Test
    void isThreat_sameSquare() {
        assertFalse(ThirdTask.isThreat("d4", "d4"));
    }

    // ===== Цвет клеток =====

    @Test
    void getSquareColor_a1_isBlack() {
        assertEquals("black", ThirdTask.getSquareColor("a1"));
    }

    @Test
    void getSquareColor_h1_isWhite() {
        assertEquals("white", ThirdTask.getSquareColor("h1"));
    }

    @Test
    void getSquareColor_f1_isWhite() {
        assertEquals("white", ThirdTask.getSquareColor("f1"));
    }

    @Test
    void getSquareColor_b5_isBlack() {
        assertEquals("black", ThirdTask.getSquareColor("b5"));
    }

    // ===== Доступные ходы =====

    @Test
    void getAvailableMoves_cornerSquare() {
        // Слон на a1 может идти только по одной диагонали: b2, c3, d4, e5, f6, g7, h8
        List<String> moves = ThirdTask.getAvailableMoves("a1");
        assertEquals(List.of("b2", "c3", "d4", "e5", "f6", "g7", "h8"), moves);
    }

    @Test
    void getAvailableMoves_centerSquare() {
        // Слон на d4 имеет 4 диагонали
        List<String> moves = ThirdTask.getAvailableMoves("d4");
        // Ожидаем 13 ходов (3+3+3+4 или类似)
        assertEquals(13, moves.size());
        assertTrue(moves.contains("e5"));
        assertTrue(moves.contains("c3"));
        assertTrue(moves.contains("e3"));
        assertTrue(moves.contains("c5"));
    }

    @Test
    void getAvailableMoves_edgeSquare() {
        List<String> moves = ThirdTask.getAvailableMoves("a8");
        // Только одна диагональ: b7, c6, d5, e4, f3, g2, h1
        assertEquals(List.of("b7", "c6", "d5", "e4", "f3", "g2", "h1"), moves);
    }

    // ===== Комплексный анализ =====

    @Test
    void analyzeBishop_exampleFromTask() {
        String result = ThirdTask.analyzeBishop("f1", "b5");
        assertTrue(result.contains("Угроза: есть"));
        assertTrue(result.contains("Цвет клетки слона: white"));
        assertTrue(result.contains("Цвет клетки цели: black"));
    }
}