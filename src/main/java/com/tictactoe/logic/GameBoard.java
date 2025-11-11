package com.tictactoe.logic;

/**
 * Représente le plateau de jeu et gère la logique du Morpion.
 */
public class GameBoard {
    private static final int BOARD_SIZE = 3;
    private char[][] board; // Matrice 3x3 représentant le plateau
    
    /**
     * Constructeur qui initialise le plateau vide.
     */
    public GameBoard() {
        board = new char[BOARD_SIZE][BOARD_SIZE];
        resetBoard();
    }
    
    /**
     * Joue un coup à la position spécifiée.
     * 
     * @param row la ligne (0-2)
     * @param col la colonne (0-2)
     * @param player le joueur ('X' ou 'O')
     * @return true si le coup a été joué avec succès, false sinon
     */
    public boolean playMove(int row, int col, char player) {
        // Vérifie que les coordonnées sont valides
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Vérifie que la case est vide
        if (board[row][col] != '\0' && board[row][col] != ' ') {
            return false; // Case déjà occupée
        }
        
        // Place le symbole du joueur
        board[row][col] = player;
        return true;
    }
    
    /**
     * Vérifie si le joueur spécifié a gagné.
     * 
     * @param player le joueur à vérifier ('X' ou 'O')
     * @return true si le joueur a gagné, false sinon
     */
    public boolean checkWin(char player) {
        // Vérifie les lignes
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[i][0] == player && 
                board[i][1] == player && 
                board[i][2] == player) {
                return true;
            }
        }
        
        // Vérifie les colonnes
        for (int j = 0; j < BOARD_SIZE; j++) {
            if (board[0][j] == player && 
                board[1][j] == player && 
                board[2][j] == player) {
                return true;
            }
        }
        
        // Vérifie la diagonale principale (haut-gauche vers bas-droite)
        if (board[0][0] == player && 
            board[1][1] == player && 
            board[2][2] == player) {
            return true;
        }
        
        // Vérifie la diagonale secondaire (haut-droite vers bas-gauche)
        if (board[0][2] == player && 
            board[1][1] == player && 
            board[2][0] == player) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Vérifie si le plateau est plein (égalité).
     * 
     * @return true si toutes les cases sont occupées, false sinon
     */
    public boolean isBoardFull() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == '\0' || board[i][j] == ' ') {
                    return false; // Il reste au moins une case vide
                }
            }
        }
        return true; // Toutes les cases sont occupées
    }
    
    /**
     * Réinitialise le plateau de jeu.
     */
    public void resetBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' '; // Initialise toutes les cases à vide
            }
        }
    }
    
    /**
     * Obtient le symbole à la position spécifiée.
     * 
     * @param row la ligne
     * @param col la colonne
     * @return le symbole à cette position ('X', 'O', ou ' ' si vide)
     */
    public char getCell(int row, int col) {
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return ' ';
        }
        return board[row][col];
    }
}

