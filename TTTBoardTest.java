package edu.uc.lab07b;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TTTBoardTest {

    @Test
    public void testPlaceAndGet() {
        TTTBoard b = new TTTBoard();
        assertTrue(b.place(0,0,Player.X));
        assertEquals(Player.X, b.get(0,0));
        assertFalse(b.place(0,0,Player.O));
    }

    @Test
    public void testWinnerRow() {
        TTTBoard b = new TTTBoard();
        b.place(1,0,Player.O);
        b.place(1,1,Player.O);
        b.place(1,2,Player.O);
        assertEquals(Player.O, b.checkWinner());
    }

    @Test
    public void testWinnerDiag() {
        TTTBoard b = new TTTBoard();
        b.place(0,0,Player.X);
        b.place(1,1,Player.X);
        b.place(2,2,Player.X);
        assertEquals(Player.X, b.checkWinner());
    }

    @Test
    public void testFull() {
        TTTBoard b = new TTTBoard();
        Player[] seq = {Player.X, Player.O};
        int idx = 0;
        for (int r=0; r<3; r++) for (int c=0; c<3; c++) b.place(r,c,seq[(idx++)%2]);
        assertTrue(b.isFull());
    }
}
