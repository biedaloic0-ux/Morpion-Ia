package ai;


public class GameEngine {

    private final Board board;                     // Plateau du jeu
    private final ConsoleUI ui;                    // Interface console
    private final AiMoveService aiMoveService;     // Service IA
    private final PersistenceServiceInterface persistence; // Sauvegarde fichier

    private final char humanSymbol = 'X';
    private final char aiSymbol = 'O';

    private final StringBuilder movesHistory = new StringBuilder();

    
    public GameEngine(
            ConsoleUI ui,
            AiMoveService aiMoveService,
            PersistenceServiceInterface persistence
    ) {
        this.board = new Board();
        this.ui = ui;
        this.aiMoveService = aiMoveService;
        this.persistence = persistence;
    }

    
    // Lance une partie complète.
    
    public void playGame() {

        ui.printMessage("Bienvenue dans le morpion IA !");
        ui.printMessage("Vous êtes X, l'IA est O.");

        char winner = ' ';

        while (true) {

            //  Tour du joueur 
            ui.printBoard(board);
            playerTurn();

            winner = board.checkWinner();
            if (winner != ' ' || board.isFull()) break;

            // Tour de l'ia
            ui.printBoard(board);
            ui.printMessage("Tour de l'IA...");
            aiTurn();

            winner = board.checkWinner();
            if (winner != ' ' || board.isFull()) break;
        }

       
        ui.printBoard(board);
        ui.printResult(winner, humanSymbol, aiSymbol);

        // Sauvegarde
        String result =
                (winner == humanSymbol) ? "X" :
                (winner == aiSymbol) ? "O" :
                "NUL";

        persistence.saveGame(movesHistory.toString(), result);
        ui.printMessage("Partie sauvegardée dans morpion_save.txt");
    }

 
    private void playerTurn() {
        boolean played = false;

        while (!played) {

            int[] move = ui.askMove(humanSymbol);
            int row = move[0];
            int col = move[1];

            played = board.playMove(row, col, humanSymbol);

            if (!played) {
                ui.printMessage("Coup invalide, réessayez.");
            } else {
                movesHistory.append("Joueur: ").append(row).append(",").append(col).append("\n");
            }
        }
    }

  // tour de l'ia
    private void aiTurn() {
        try {
            int[] move = aiMoveService.getAiMove(board);

            if (move != null) {
                boolean played = board.playMove(move[0], move[1], aiSymbol);

                if (!played) {
                    ui.printMessage("Coup IA invalide → premier coup libre.");
                    playFirstAvailable();
                } else {
                    movesHistory.append("IA: ").append(move[0]).append(",").append(move[1]).append("\n");
                }

            } else {
                ui.printMessage("IA incompréhensible → premier coup libre.");
                playFirstAvailable();
            }

        } catch (Exception e) {
            ui.printMessage("Erreur IA → premier coup libre.");
            playFirstAvailable();
        }
    }

    // Joue la première case vide
    
    private void playFirstAvailable() {
        char[][] g = board.getGrid();

        if (g[0][0] == ' ') { board.playMove(0,0,aiSymbol); return; }
        if (g[0][1] == ' ') { board.playMove(0,1,aiSymbol); return; }
        if (g[0][2] == ' ') { board.playMove(0,2,aiSymbol); return; }

        if (g[1][0] == ' ') { board.playMove(1,0,aiSymbol); return; }
        if (g[1][1] == ' ') { board.playMove(1,1,aiSymbol); return; }
        if (g[1][2] == ' ') { board.playMove(1,2,aiSymbol); return; }

        if (g[2][0] == ' ') { board.playMove(2,0,aiSymbol); return; }
        if (g[2][1] == ' ') { board.playMove(2,1,aiSymbol); return; }
        if (g[2][2] == ' ') { board.playMove(2,2,aiSymbol); return; }
    }
}
