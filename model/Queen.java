/**
 * Peça: Rainha. Movimenta-se em linha reta (vertical, horizontal e diagonal).
 */
/**
 * Implementa a lógica de movimentação da Rainha (torre + bispo).
 */
/**
 * Classe que representa a Rainha e sua movimentação (combina torre + bispo).
 */

package model;

public class Queen extends Piece {
    public Queen(boolean isWhite) { super(isWhite); }

    public String getSymbol() { return isWhite() ? "♕" : "♛"; }

    public boolean isValidMove(int fromX, int fromY, int toX, int toY, Piece[][] board) {
        return new Rook(isWhite()).isValidMove(fromX, fromY, toX, toY, board)
            || new Bishop(isWhite()).isValidMove(fromX, fromY, toX, toY, board);
    }
}