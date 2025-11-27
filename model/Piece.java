/**
 * Classe abstrata base para todas as peças do jogo.
 * Define a cor da peça, símbolo Unicode e método abstrato de validação de movimento.
 */
/**
 * Classe abstrata base para todas as peças de xadrez, define estrutura e contrato para movimentação.
 */
/**
 * Classe abstrata base para todas as peças. Contém informações sobre cor e movimentos.
 */

package model;

import java.io.Serializable;

public abstract class Piece implements Serializable {
    private final boolean isWhite;
    public Piece(boolean isWhite) { this.isWhite = isWhite; }
    public boolean isWhite() { return isWhite; }
    public abstract String getSymbol();
    public abstract boolean isValidMove(int fromX, int fromY, int toX, int toY, Piece[][] board);
}