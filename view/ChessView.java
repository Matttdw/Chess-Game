/**
 * Interface gráfica construída com Java Swing.
 * Mostra o tabuleiro 8x8 com botões, mensagens de status e atualizações visuais.
 */
/**
 * Interface gráfica construída com Swing, responsável por mostrar o tabuleiro e mensagens ao usuário.
 */
/**
 * Classe responsável pela interface gráfica com Swing: tabuleiro, botões e mensagens.
 */

package view;

import javax.swing.*;
import java.awt.*;

public class ChessView extends JFrame {
    private final JButton[][] buttons = new JButton[8][8];
    private final JLabel statusLabel = new JLabel("Turn: White");

    public ChessView() {
        setTitle("Chess Game");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(8, 8));
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                buttons[i][j] = new JButton();
                boardPanel.add(buttons[i][j]);
            }
        }
        add(boardPanel, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        setSize(600, 600);
        setVisible(true);
    }

    public JButton[][] getButtons() { return buttons; }
    public void updateStatus(String text) { statusLabel.setText(text); }
}