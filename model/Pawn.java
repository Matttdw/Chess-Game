/**
 * Peça: Peão. Movimenta-se para frente e captura na diagonal.
 * Pode avançar duas casas se estiver na posição inicial.
 */
/**
 * Implementa a lógica de movimentação do Peão.
 */
/**
 * Classe que representa o Peão e suas regras básicas de movimentação.
 */

package model;

public class Pawn extends Piece {
    public Pawn(boolean isWhite) { super(isWhite); }

    public String getSymbol() { return isWhite() ? "♙" : "♟"; }

    public boolean isValidMove(int fromX, int fromY, int toX, int toY, Piece[][] board) {
        int dir = isWhite() ? -1 : 1;
        if (fromY == toY && board[toX][toY] == null) {
            if (toX - fromX == dir) return true;
            if ((isWhite() && fromX == 6 || !isWhite() && fromX == 1) && toX - fromX == 2 * dir)
                return board[fromX + dir][fromY] == null;
        } else if (Math.abs(fromY - toY) == 1 && toX - fromX == dir && board[toX][toY] != null) {
            return board[toX][toY].isWhite() != isWhite();
        }
        return false;
    }
}