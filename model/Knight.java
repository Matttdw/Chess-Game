/**
 * Peça: Cavalo. Movimenta-se em 'L' (duas casas em uma direção e uma em perpendicular).
 */
/**
 * Implementa a lógica de movimentação do Cavalo.
 */
/**
 * Classe que representa o Cavalo e sua movimentação em L.
 */

package model;

public class Knight extends Piece {
    public Knight(boolean isWhite) { super(isWhite); }

    public String getSymbol() { return isWhite() ? "♘" : "♞"; }

    public boolean isValidMove(int fromX, int fromY, int toX, int toY, Piece[][] board) {
        int dx = Math.abs(fromX - toX), dy = Math.abs(fromY - toY);
        return dx * dy == 2;
    }
}