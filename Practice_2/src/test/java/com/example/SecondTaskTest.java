package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SecondTaskTest {

    // ===== Ладья =====

    @Test
    void rook_verticalMove() {
        // ладья h1 к h8: да (одна вертикаль)
        assertTrue(SecondTask.rookCanMove("h1", "h8"));
    }

    @Test
    void rook_horizontalMove() {
        assertTrue(SecondTask.rookCanMove("a1", "h1"));
    }

    @Test
    void rook_diagonalMove_shouldBeFalse() {
        assertFalse(SecondTask.rookCanMove("a1", "h8"));
    }

    @Test
    void rook_sameSquare() {
        // На ту же клетку — технически ход возможен (но бессмыслен)
        assertTrue(SecondTask.rookCanMove("d4", "d4"));
    }

    // ===== Слон =====

    @Test
    void bishop_diagonalMove() {
        assertTrue(SecondTask.bishopCanMove("a1", "h8"));
    }

    @Test
    void bishop_nonDiagonalMove() {
        // слон h1 к g3: нет
        // h1=(8,1), g3=(7,3). |8-7|=1, |1-3|=2. Не диагональ.
        assertFalse(SecondTask.bishopCanMove("h1", "g3"));
    }

    @Test
    void bishop_sameColorSquares() {
        // a1 и h8 — обе чёрные, слон может пойти
        assertTrue(SecondTask.bishopCanMove("a1", "h8"));
    }

    @Test
    void bishop_differentColorSquares() {
        // a1 (чёрная) и a2 (белая) — слон не может
        assertFalse(SecondTask.bishopCanMove("a1", "a2"));
    }

    @Test
    void bishop_sameSquare() {
        assertFalse(SecondTask.bishopCanMove("d4", "d4"));
    }
}