/**
 * Peça: Torre. Movimenta-se em linhas retas horizontais e verticais.
 */
/**
 * Implementa a lógica de movimentação da Torre.
 */
/**
 * Classe que representa a Torre e sua movimentação em linha reta.
 */

package model;

public class Rook extends Piece {
    public Rook(boolean isWhite) { super(isWhite); }

    public String getSymbol() { return isWhite() ? "♖" : "♜"; }

    public boolean isValidMove(int fromX, int fromY, int toX, int toY, Piece[][] board) {
        return (fromX == toX || fromY == toY);
    }
}