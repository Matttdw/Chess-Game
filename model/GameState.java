/**
 * Representa o estado completo do tabuleiro de xadrez.
 * Gerencia a matriz de peças, o turno dos jogadores e a lógica de movimentação básica.
 */
/**
 * Gerencia o estado atual do tabuleiro, movimentação de peças e controle de turno.
 */
/**
 * Classe responsável por representar o estado do tabuleiro e controlar as jogadas.
 */

package model;

import java.io.*;

public class GameState implements Serializable {
    private final Piece[][] board;
    private boolean whiteTurn;

    public GameState() {
        board = new Piece[8][8];
        setupBoard();
        whiteTurn = true;
    }

    private void setupBoard() {
        for (int i = 0; i < 8; i++) {
            board[1][i] = new Pawn(false);
            board[6][i] = new Pawn(true);
        }
        board[0][0] = new Rook(false); board[0][7] = new Rook(false);
        board[7][0] = new Rook(true);  board[7][7] = new Rook(true);
        board[0][1] = new Knight(false); board[0][6] = new Knight(false);
        board[7][1] = new Knight(true);  board[7][6] = new Knight(true);
        board[0][2] = new Bishop(false); board[0][5] = new Bishop(false);
        board[7][2] = new Bishop(true);  board[7][5] = new Bishop(true);
        board[0][3] = new Queen(false);  board[0][4] = new King(false);
        board[7][3] = new Queen(true);   board[7][4] = new King(true);
    }

    public Piece[][] getBoard() { return board; }

    public boolean isWhiteTurn() { return whiteTurn; }
    /** Alterna entre o turno branco e preto */
    public void switchTurn() { whiteTurn = !whiteTurn; }

    /** Move uma peça no tabuleiro e alterna o turno */
    public void movePiece(int fromX, int fromY, int toX, int toY) {
        board[toX][toY] = board[fromX][fromY];
        board[fromX][fromY] = null;
        switchTurn();
    }

    public boolean hasKing(boolean white) {
        for (Piece[] row : board)
            for (Piece p : row)
                if (p instanceof King && p.isWhite() == white)
                    return true;
        return false;
    }

    public static void save(GameState state, String file) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(state);
        }
    }

    public static GameState load(String file) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (GameState) in.readObject();
        }
    }
}