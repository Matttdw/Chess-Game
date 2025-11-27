/**
 * Peça: Bispo. Movimenta-se apenas na diagonal.
 */
/**
 * Implementa a lógica de movimentação do Bispo.
 */
/**
 * Classe que representa o Bispo e sua movimentação em diagonal.
 */

package model;

public class Bishop extends Piece {
    public Bishop(boolean isWhite) { super(isWhite); }

    public String getSymbol() { return isWhite() ? "♗" : "♝"; }

    public boolean isValidMove(int fromX, int fromY, int toX, int toY, Piece[][] board) {
        return Math.abs(fromX - toX) == Math.abs(fromY - toY);
    }
}