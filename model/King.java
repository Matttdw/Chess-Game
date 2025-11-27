/**
 * Peça: Rei. Movimenta-se uma casa em qualquer direção.
 */
/**
 * Implementa a lógica de movimentação do Rei.
 */
/**
 * Classe que representa o Rei e sua movimentação simples (1 casa ao redor).
 */

package model;

public class King extends Piece {
    public King(boolean isWhite) { super(isWhite); }

    public String getSymbol() { return isWhite() ? "♔" : "♚"; }

    public boolean isValidMove(int fromX, int fromY, int toX, int toY, Piece[][] board) {
        int dx = Math.abs(fromX - toX), dy = Math.abs(fromY - toY);
        return dx <= 1 && dy <= 1;
    }
}