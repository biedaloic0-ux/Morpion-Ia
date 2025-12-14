package ai;

import java.util.Scanner;

public class ConsoleUI {

    private final Scanner scanner = new Scanner(System.in);

    // Affichage du plateau
    public void printMessage(String msg) {
        System.out.println(msg);
    }
    
    public void printBoard(Board board) {
    	
    	board.printBoard();
    }

    // Demande du coup joueur
    
    public int[] askMove(char symbol) {
        System.out.print("Joueur " + symbol + " - entrez votre coup (row col) : ");
        int row = scanner.nextInt();
        int col = scanner.nextInt();
        return new int[] { row, col };
    }

    // Affichage du résultat final
    
    public void printResult(char winner, char humanSymbol, char aiSymbol) {
        if (winner == humanSymbol) {
            System.out.println("Bravo, vous avez gagné !");
        } else if (winner == aiSymbol) {
            System.out.println("L'IA a gagné !");
        } else {
            System.out.println("Match nul !");
        }
    }
}
