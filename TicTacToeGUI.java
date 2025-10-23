package edu.uc.lab07b;

import javax.swing.*;
import java.awt.*;

public class TicTacToeGUI extends JFrame {
    private final Game game = new Game();
    private final TTTTileButton[][] buttons = new TTTTileButton[3][3];
    private final JLabel status = new JLabel("Welcome to Tic Tac Toe");

    public TicTacToeGUI() {
        super("Lab07B - OOP Tic Tac Toe");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        buildUI();
        pack();
        setLocationRelativeTo(null);
        refresh();
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout(8, 8));
        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                TTTTileButton b = new TTTTileButton(r, c);
                buttons[r][c] = b;
                b.addActionListener(_ -> {
                    if (game.makeMove(b.getRow(), b.getCol())) {
                        refresh();
                    }
                });
                boardPanel.add(b);
            }
        }

        JButton newGame = new JButton("New Game");
        newGame.addActionListener(_ -> {
            game.reset();
            refresh();
        });

        JPanel bottom = new JPanel(new BorderLayout(4, 4));
        bottom.add(status, BorderLayout.CENTER);
        bottom.add(newGame, BorderLayout.EAST);

        root.add(boardPanel, BorderLayout.CENTER);
        root.add(bottom, BorderLayout.SOUTH);
        setContentPane(root);
    }

    private void refresh() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                buttons[r][c].setMark(game.getCell(r, c));
                buttons[r][c].setEnabled(!game.isGameOver() && game.getCell(r, c) == Player.NONE);
            }
        }

        if (game.isGameOver()) {
            if (game.getWinner() == Player.NONE) {
                status.setText("Draw");
            } else {
                status.setText("Winner: " + game.getWinner());
            }
        } else {
            status.setText("Next: " + game.getCurrent());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicTacToeGUI().setVisible(true));
    }
}
