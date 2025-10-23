package edu.uc.lab07b;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameTest {

    @Test
    public void testTurnSwitchingAndWin() {
        Game g = new Game();
        assertEquals(Player.X, g.getCurrent());
        assertTrue(g.makeMove(0,0));
        assertEquals(Player.O, g.getCurrent());
        g.makeMove(1,0);
        g.makeMove(0,1);
        g.makeMove(1,1);
        g.makeMove(0,2);
        assertTrue(g.isGameOver());
        assertEquals(Player.X, g.getWinner());
    }

    @Test
    public void testInvalidMove() {
        Game g = new Game();
        assertTrue(g.makeMove(0,0));
        assertFalse(g.makeMove(0,0));
    }
}
