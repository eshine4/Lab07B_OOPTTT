package edu.uc.lab07b;

public class Game {
    private final TTTBoard board;
    private Player current;
    private Player winner;
    private boolean gameOver;

    public Game() {
        board = new TTTBoard();
        reset();
    }

    public boolean makeMove(int row, int col) {
        if (gameOver) return false;
        boolean placed = board.place(row, col, current);
        if (!placed) return false;
        winner = board.checkWinner();
        if (winner != Player.NONE) {
            gameOver = true;
        } else if (board.isFull()) {
            winner = Player.NONE;
            gameOver = true;
        } else {
            current = current.toggle();
        }
        return true;
    }

    public void reset() {
        board.reset();
        current = Player.X;
        winner = Player.NONE;
        gameOver = false;
    }

    public Player getCurrent() {
        return current;
    }

    public Player getWinner() {
        return winner;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public Player getCell(int row, int col) {
        return board.get(row, col);
    }
}
