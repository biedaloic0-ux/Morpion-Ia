package ai;

import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;


public class FilePersistenceService implements PersistenceServiceInterface {

    private static final String SAVE_FILE = "morpion_save.txt";


    public void saveGame(String moves, String result) {
        try (FileWriter writer = new FileWriter(SAVE_FILE, true)) {
            writer.write("Partie :\n");
            writer.write(moves); // Historique des Tours
            writer.write("\nRésultat : " + result + "\n");
            writer.write("--------------------\n");
        } catch (IOException e) {
            System.out.println("Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }


    public String loadLastGame() {
        StringBuilder gameData = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(SAVE_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                gameData.append(line).append("\n");
            }
        } catch (IOException e) {
            System.out.println("Erreur lors du chargement de la partie : " + e.getMessage());
        }
        return gameData.toString();
    }
}
