package ai;

public class Board {

	
	private final char[][] grid = new char[3][3];
	
	public Board() {
		initBoard();
	}
	
	private void initBoard() {
		
		initRow(0);
		initRow(1);
		initRow(2);
		
}
	private void initRow(int row) {
		grid[row][0]=' ';
		grid[row][1]=' ';
		grid[row][2]=' ';
}
	 public void printBoard() {
	        System.out.println("-------");
	        printRow(0);
	        System.out.println("-------");
	        printRow(1);
	        System.out.println("-------");
	        printRow(2);
	        System.out.println("-------");
	    }

	    private void printRow(int row) {
	        System.out.println("|" + grid[row][0] + "|" + grid[row][1] + "|" + grid[row][2] + "|");
	    }

	    //Tente de jouer un coup
	    
	    public boolean playMove(int row, int col, char symbol) {
	      
	    	
	        if (row < 0 || row > 2) return false;
	        if (col < 0 || col > 2) return false;

	        // Vérifie que la case est vide
	        
	        if (grid[row][col] != ' ') return false;

	        // Joue le coup
	        
	        grid[row][col] = symbol;
	        return true;
	    }

	    // Vérifie si quelquun  a gagner
	    
	    public char checkWinner() {

	        // Vérifie les 3 lignes
	        char winner = rowWinner(0);
	        if (winner != ' ') return winner;

	        winner = rowWinner(1);
	        if (winner != ' ') return winner;

	        winner = rowWinner(2);
	        if (winner != ' ') return winner;

	        // Vérifie les 3 colonnes
	        winner = colWinner(0);
	        if (winner != ' ') return winner;

	        winner = colWinner(1);
	        if (winner != ' ') return winner;

	        winner = colWinner(2);
	        if (winner != ' ') return winner;

	        // la Diagonale 
	        
	        if (grid[0][0] != ' ' &&
	            grid[0][0] == grid[1][1] &&
	            grid[1][1] == grid[2][2]) {
	            return grid[0][0];
	        }

	        // Diagonale secondaire
	        if (grid[0][2] != ' ' &&
	            grid[0][2] == grid[1][1] &&
	            grid[1][1] == grid[2][0]) {
	            return grid[0][2];
	        }

	        return ' ';
	    }

	    private char rowWinner(int row) {
	        if (grid[row][0] != ' ' &&
	            grid[row][0] == grid[row][1] &&
	            grid[row][1] == grid[row][2]) {
	            return grid[row][0];
	        }
	        return ' ';
	    }

	    private char colWinner(int col) {
	        if (grid[0][col] != ' ' &&
	            grid[0][col] == grid[1][col] &&
	            grid[1][col] == grid[2][col]) {
	            return grid[0][col];
	        }
	        return ' ';
	    }

	    public boolean isFull() {
	        return
	            grid[0][0] != ' ' &&
	            grid[0][1] != ' ' &&
	            grid[0][2] != ' ' &&
	            grid[1][0] != ' ' &&
	            grid[1][1] != ' ' &&
	            grid[1][2] != ' ' &&
	            grid[2][0] != ' ' &&
	            grid[2][1] != ' ' &&
	            grid[2][2] != ' ';
	    }

	    public char[][] getGrid() {
	        return grid;
	    }
	}
