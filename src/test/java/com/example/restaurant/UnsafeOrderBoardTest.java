package com.example.restaurant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class UnsafeOrderBoardTest {

    @Test
    void boardOverflowsWhenManyCooksUseUnsynchronizedTable() throws InterruptedException {
        UnsafeOrderBoard board = new UnsafeOrderBoard(1);

        Thread cook1 = new Thread(new Cook(board, 1, 0, "Cook-1"));
        Thread cook2 = new Thread(new Cook(board, 1, 0, "Cook-2"));

        cook1.start();
        cook2.start();

        cook1.join();
        cook2.join();

        assertTrue(board.size() > board.capacity(), "Table should overflow without synchronization");
        assertTrue(board.isOverflowDetected(), "Overflow flag should be set for unsynchronized board");
        assertEquals(2, board.size(), "Both cooks placed their dishes ignoring capacity");
    }
}
