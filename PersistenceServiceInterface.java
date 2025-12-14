package ai;

/**
 * Interface de persistance des données du jeu.
 */
public interface PersistenceServiceInterface {

    
    void saveGame(String moves, String result);

    
    String loadLastGame();
}
