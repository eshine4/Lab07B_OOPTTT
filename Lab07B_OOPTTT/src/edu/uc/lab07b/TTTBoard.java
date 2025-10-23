package edu.uc.lab07b;

public class TTTBoard {
    private final Player[][] cells = new Player[3][3];

    public TTTBoard() {
        reset();
    }

    public void reset() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                cells[r][c] = Player.NONE;
            }
        }
    }

    public boolean place(int row, int col, Player p) {
        if (row < 0 || row > 2 || col < 0 || col > 2) return false;
        if (p == null || p == Player.NONE) return false;
        if (cells[row][col] != Player.NONE) return false;
        cells[row][col] = p;
        return true;
    }

    public Player get(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) return Player.NONE;
        return cells[row][col];
    }

    public boolean isFull() {
        for (int r = 0; r < 3; r++) for (int c = 0; c < 3; c++) if (cells[r][c] == Player.NONE) return false;
        return true;
    }

    public Player checkWinner() {
        for (int r = 0; r < 3; r++) {
            if (cells[r][0] != Player.NONE && cells[r][0] == cells[r][1] && cells[r][1] == cells[r][2]) return cells[r][0];
        }
        for (int c = 0; c < 3; c++) {
            if (cells[0][c] != Player.NONE && cells[0][c] == cells[1][c] && cells[1][c] == cells[2][c]) return cells[0][c];
        }
        if (cells[0][0] != Player.NONE && cells[0][0] == cells[1][1] && cells[1][1] == cells[2][2]) return cells[0][0];
        if (cells[0][2] != Player.NONE && cells[0][2] == cells[1][1] && cells[1][1] == cells[2][0]) return cells[0][2];
        return Player.NONE;
    }
}
