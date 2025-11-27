/**
 * Controlador que integra o modelo (GameState) e a interface gráfica (ChessView).
 * Gerencia os eventos de clique, verifica movimentações, alterna turnos e controla o ranking.
 */
/**
 * Controla os eventos do jogo, movimentação das peças, turnos, e integra o modelo com a interface.
 */
/**
 * Classe responsável por controlar a lógica do jogo, movimentações e atualizações da interface.
 */

package controller;

import model.GameState;
import model.Piece;
import model.Ranking;
import view.ChessView;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.Map;

public class GameController {
    private final GameState model;
    private final ChessView view;
    private final Ranking ranking;
    private int fromX = -1, fromY = -1;
    private static final String SAVE_FILE = "game.ser";
    private static final String RANKING_FILE = "ranking.ser";
    private final String whiteName = "Branco";
    private final String blackName = "Preto";

    public GameController(GameState model, ChessView view) {
        this.model = model;
        this.view = view;
        this.ranking = loadRanking();
        setupListeners();
        updateView();
        showRankingDialog(); // Mostrar ranking ao iniciar
    }

    private Ranking loadRanking() {
        try {
            File file = new File(RANKING_FILE);
            if (file.exists()) return Ranking.load(RANKING_FILE);
        } catch (Exception ignored) {}
        return new Ranking();
    }

    private void setupListeners() {
        JButton[][] buttons = view.getButtons();
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                int x = i, y = j;
                buttons[i][j].addActionListener(e -> handleClick(x, y));
            }
        }
    }

    /** Lida com cliques no tabuleiro, selecionando e movendo peças */
    private void handleClick(int x, int y) {
        JButton[][] buttons = view.getButtons();
        if (fromX == -1 && model.getBoard()[x][y] != null && model.getBoard()[x][y].isWhite() == model.isWhiteTurn()) {
            fromX = x;
            fromY = y;
            view.updateStatus("Selecione o destino da peça");
            buttons[x][y].setBackground(Color.YELLOW);
        } else if (fromX != -1) {
            buttons[fromX][fromY].setBackground(null);
            Piece selected = model.getBoard()[fromX][fromY];
            Piece target = model.getBoard()[x][y];
            if (selected != null && selected.isValidMove(fromX, fromY, x, y, model.getBoard())) {
                if (target == null || target.isWhite() != selected.isWhite()) {
                    model.movePiece(fromX, fromY, x, y);
                    updateView();
                    try {
                        if (model.hasKing(true) && model.hasKing(false)) {
                            GameState.save(model, SAVE_FILE);
                        } else {
                            new File(SAVE_FILE).delete();
                            String winner = model.hasKing(true) ? whiteName : blackName;
                            view.updateStatus("Fim de jogo! Vitória do jogador " + winner);
                            ranking.addWin(winner);
                            Ranking.save(ranking, RANKING_FILE);
                            showRankingDialog();
                        }
                    } catch (Exception ignored) {}
                } else {
                    view.updateStatus("Movimento inválido: não pode capturar uma peça aliada");
                }
            } else {
                view.updateStatus("Movimento inválido");
            }
            fromX = fromY = -1;
        }
    }

    /** Atualiza os botões do tabuleiro com o estado atual */
    private void updateView() {
        JButton[][] buttons = view.getButtons();
        Piece[][] board = model.getBoard();
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                buttons[i][j].setText(board[i][j] == null ? "" : board[i][j].getSymbol());
                buttons[i][j].setBackground(null);
            }
        }
        view.updateStatus("Turno do jogador " + (model.isWhiteTurn() ? whiteName : blackName));
    }

    private void showRankingDialog() {
        StringBuilder sb = new StringBuilder("Ranking de Vitórias:\n");
        for (Map.Entry<String, Integer> entry : ranking.getScores().entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append(" vitória(s)\n");
        }
        JOptionPane.showMessageDialog(view, sb.toString(), "Ranking", JOptionPane.INFORMATION_MESSAGE);
    }
}