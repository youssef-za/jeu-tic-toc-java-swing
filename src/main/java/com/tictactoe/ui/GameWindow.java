package com.tictactoe.ui;

import com.tictactoe.logic.GameBoard;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Fenêtre principale du jeu Morpion (Tic-Tac-Toe).
 */
public class GameWindow extends JFrame {
    private JButton[][] buttons;
    private char currentPlayer; // 'X' ou 'O'
    private GameBoard gameBoard;
    private boolean gameOver;
    private JLabel statusLabel;
    
    // Couleurs du thème
    private static final Color BACKGROUND_COLOR = new Color(45, 45, 60);
    private static final Color BUTTON_COLOR = new Color(255, 255, 255);
    private static final Color BUTTON_HOVER = new Color(240, 240, 250);
    private static final Color X_COLOR = new Color(231, 76, 60); // Rouge vif
    private static final Color O_COLOR = new Color(52, 152, 219); // Bleu vif
    private static final Color BORDER_COLOR = new Color(200, 200, 220);
    private static final Color TEXT_COLOR = new Color(255, 255, 255);
    
    /**
     * Constructeur qui initialise la fenêtre du jeu.
     */
    public GameWindow() {
        gameBoard = new GameBoard();
        currentPlayer = 'X'; // X commence
        gameOver = false;
        initializeUI();
    }
    
    /**
     * Initialise l'interface utilisateur.
     */
    private void initializeUI() {
        // Configuration de la fenêtre
        setTitle("Morpion - Java Swing");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null); // Centre la fenêtre
        
        // Configuration du fond de la fenêtre
        getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Panneau principal avec BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Panneau de statut en haut
        JPanel statusPanel = createStatusPanel();
        mainPanel.add(statusPanel, BorderLayout.NORTH);
        
        // Panneau du plateau de jeu
        JPanel boardPanel = createBoardPanel();
        mainPanel.add(boardPanel, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    /**
     * Crée le panneau de statut.
     */
    private JPanel createStatusPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        statusLabel = new JLabel("Tour du joueur X");
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        statusLabel.setForeground(TEXT_COLOR);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        panel.add(statusLabel);
        return panel;
    }
    
    /**
     * Crée le panneau du plateau de jeu.
     */
    private JPanel createBoardPanel() {
        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 8, 8));
        boardPanel.setBackground(BACKGROUND_COLOR);
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Initialisation du tableau de boutons
        buttons = new JButton[3][3];
        
        // Création des 9 boutons
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                JButton button = createStyledButton();
                
                // Ajout du listener pour gérer les clics
                final int row = i;
                final int col = j;
                button.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        handleButtonClick(row, col);
                    }
                });
                
                buttons[i][j] = button;
                boardPanel.add(button);
            }
        }
        
        return boardPanel;
    }
    
    /**
     * Crée un bouton stylisé avec des effets visuels.
     */
    private JButton createStyledButton() {
        JButton button = new JButton();
        button.setFont(new Font("Segoe UI", Font.BOLD, 56));
        button.setFocusPainted(false);
        button.setBackground(BUTTON_COLOR);
        button.setForeground(new Color(100, 100, 100));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 3),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        
        // Effet hover
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (button.isEnabled() && button.getText().isEmpty()) {
                    button.setBackground(BUTTON_HOVER);
                }
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                if (button.isEnabled()) {
                    button.setBackground(BUTTON_COLOR);
                }
            }
        });
        
        return button;
    }
    
    /**
     * Gère le clic sur un bouton de la grille.
     * 
     * @param row la ligne du bouton cliqué
     * @param col la colonne du bouton cliqué
     */
    private void handleButtonClick(int row, int col) {
        // Ne fait rien si le jeu est terminé
        if (gameOver) {
            return;
        }
        
        // Vérifie si le coup peut être joué
        if (gameBoard.playMove(row, col, currentPlayer)) {
            // Met à jour l'interface
            JButton button = buttons[row][col];
            button.setText(String.valueOf(currentPlayer));
            
            // Applique la couleur selon le joueur
            if (currentPlayer == 'X') {
                button.setForeground(X_COLOR);
            } else {
                button.setForeground(O_COLOR);
            }
            
            button.setEnabled(false);
            button.setBackground(BUTTON_COLOR);
            
            // Vérifie si le joueur actuel a gagné
            if (gameBoard.checkWin(currentPlayer)) {
                gameOver = true;
                disableAllButtons();
                updateStatus("Le joueur " + currentPlayer + " a gagné !");
                showGameOverDialog("Le joueur " + currentPlayer + " a gagné !");
                return;
            }
            
            // Vérifie si le plateau est plein (égalité)
            if (gameBoard.isBoardFull()) {
                gameOver = true;
                disableAllButtons();
                updateStatus("Match nul !");
                showGameOverDialog("Match nul !");
                return;
            }
            
            // Change de joueur pour le prochain tour
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            updateStatus("Tour du joueur " + currentPlayer);
        }
    }
    
    /**
     * Met à jour le label de statut.
     */
    private void updateStatus(String message) {
        statusLabel.setText(message);
        if (message.contains("X")) {
            statusLabel.setForeground(X_COLOR);
        } else if (message.contains("O")) {
            statusLabel.setForeground(O_COLOR);
        } else {
            statusLabel.setForeground(TEXT_COLOR);
        }
    }
    
    /**
     * Désactive tous les boutons du plateau.
     */
    private void disableAllButtons() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setEnabled(false);
                buttons[i][j].setBackground(BUTTON_COLOR);
            }
        }
    }
    
    /**
     * Affiche un popup de fin de partie avec les options "Rejouer" et "Quitter".
     * 
     * @param message le message à afficher (victoire ou match nul)
     */
    private void showGameOverDialog(String message) {
        String[] options = {"Rejouer", "Quitter"};
        int choice = JOptionPane.showOptionDialog(
            this,
            message,
            "Partie terminée",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            options,
            options[0]
        );
        
        if (choice == JOptionPane.YES_OPTION || choice == 0) {
            // L'utilisateur a choisi "Rejouer"
            resetGame();
        } else {
            // L'utilisateur a choisi "Quitter" ou a fermé la fenêtre
            System.exit(0);
        }
    }
    
    /**
     * Réinitialise le jeu pour une nouvelle partie.
     */
    private void resetGame() {
        // Réinitialise le plateau de jeu
        gameBoard.resetBoard();
        
        // Réinitialise l'état du jeu
        currentPlayer = 'X'; // X commence
        gameOver = false;
        
        // Réinitialise tous les boutons
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
                buttons[i][j].setEnabled(true);
                buttons[i][j].setBackground(BUTTON_COLOR);
                buttons[i][j].setForeground(new Color(100, 100, 100));
            }
        }
        
        // Réinitialise le statut
        updateStatus("Tour du joueur X");
    }
}
