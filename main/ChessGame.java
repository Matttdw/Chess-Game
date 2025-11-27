/**
 * Classe principal que inicializa a aplicação utilizando Swing.
 * Responsável por carregar o estado salvo do jogo (se existir) ou iniciar um novo.
 */
/**
 * Classe principal que inicia o jogo e instancia o modelo, visual e controlador.
 */
/**
 * Classe principal que inicia a aplicação com o padrão MVC.
 */

package main;

import controller.GameController;
import model.GameState;
import view.ChessView;

import javax.swing.*;
import java.io.File;

public class ChessGame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameState model;
            try {
                File file = new File("game.ser");
                if (file.exists()) {
                    model = GameState.load("game.ser");
                } else {
                    model = new GameState();
                }
            } catch (Exception e) {
                model = new GameState();
            }
            ChessView view = new ChessView();
            new GameController(model, view);
        });
    }
}