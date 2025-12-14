package ai;

public class MorpionMain {

    public static void main(String[] args) {

        ConsoleUI ui = new ConsoleUI();
        IAServiceInterface api = new AiService();
        AiMoveService aiMoves = new AiMoveService(api, 'O');
        PersistenceServiceInterface persistence = new FilePersistenceService();

        GameEngine engine = new GameEngine(ui, aiMoves, persistence);

        engine.playGame();
    }
}
