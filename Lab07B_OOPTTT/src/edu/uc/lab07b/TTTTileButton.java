package edu.uc.lab07b;

import javax.swing.JButton;

public class TTTTileButton extends JButton {
    private final int row;
    private final int col;

    public TTTTileButton(int row, int col) {
        super("");
        this.row = row;
        this.col = col;
        setFocusPainted(false);
        setFont(getFont().deriveFont(24f));
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public void setMark(Player p) {
        setText(p == Player.NONE ? "" : p.name());
        setEnabled(p == Player.NONE);
    }
}
