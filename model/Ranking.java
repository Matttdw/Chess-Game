/**
 * Gerencia o ranking de vitórias dos jogadores.
 * Permite salvar e carregar dados em arquivo serializado.
 */
/**
 * Gerencia o ranking de vitórias dos jogadores e realiza a persistência em arquivo.
 */
/**
 * Classe que gerencia o ranking de vitórias dos jogadores e faz a persistência em arquivo.
 */

package model;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class Ranking implements Serializable {
    private final Map<String, Integer> scores = new HashMap<>();

    public void addWin(String player) {
        scores.put(player, scores.getOrDefault(player, 0) + 1);
    }

    public Map<String, Integer> getScores() {
        return scores;
    }

    public static void save(Ranking ranking, String file) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(ranking);
        }
    }

    public static Ranking load(String file) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (Ranking) in.readObject();
        }
    }
}