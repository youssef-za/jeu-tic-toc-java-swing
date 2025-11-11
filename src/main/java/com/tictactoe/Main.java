package com.tictactoe;

import com.tictactoe.ui.GameWindow;

/**
 * Main entry point for the Tic-Tac-Toe game application.
 */
public class Main {
    public static void main(String[] args) {
        // Create and display the game window on the Event Dispatch Thread
        javax.swing.SwingUtilities.invokeLater(() -> {
            new GameWindow().setVisible(true);
        });
    }
}

