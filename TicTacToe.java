import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * A console-based Tic Tac Toe game for two players.
 * Players take turns placing X and O on a 3x3 grid.
 * The first player to get three in a row (horizontally, vertically, or diagonally) wins.
 */
public class TicTacToe {
    // Game board represented as a 2D array
    private char[][] board;
    
    // Current player ('X' or 'O')
    private char currentPlayer;
    
    // Scanner for user input
    private Scanner scanner;
    
    /**
     * Constructor initializes the game board and sets the first player to 'X'
     */
    public TicTacToe() {
        board = new char[3][3];
        currentPlayer = 'X';
        scanner = new Scanner(System.in);
        initializeBoard();
    }
    
    /**
     * Initializes the board with empty spaces
     */
    private void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Displays the current state of the game board
     */
    private void displayBoard() {
        System.out.println("\nCurrent Board:");
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
        System.out.println();
    }
    
    /**
     * Validates if a move is legal
     * @param row The row index (0-2)
     * @param col The column index (0-2)
     * @return true if the move is valid, false otherwise
     */
    private boolean isValidMove(int row, int col) {
        // Check if row and column are within bounds
        if (row < 0 || row >= 3 || col < 0 || col >= 3) {
            return false;
        }
        
        // Check if the position is not already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Places the current player's mark on the board
     * @param row The row index (0-2)
     * @param col The column index (0-2)
     */
    private void makeMove(int row, int col) {
        board[row][col] = currentPlayer;
    }
    
    /**
     * Checks if the current player has won the game
     * @return true if the current player has won, false otherwise
     */
    private boolean checkWin() {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == currentPlayer && 
                board[i][1] == currentPlayer && 
                board[i][2] == currentPlayer) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == currentPlayer && 
                board[1][j] == currentPlayer && 
                board[2][j] == currentPlayer) {
                return true;
            }
        }
        
        // Check diagonal (top-left to bottom-right)
        if (board[0][0] == currentPlayer && 
            board[1][1] == currentPlayer && 
            board[2][2] == currentPlayer) {
            return true;
        }
        
        // Check diagonal (top-right to bottom-left)
        if (board[0][2] == currentPlayer && 
            board[1][1] == currentPlayer && 
            board[2][0] == currentPlayer) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Checks if the game is a draw (board is full with no winner)
     * @return true if the game is a draw, false otherwise
     */
    private boolean checkDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false; // Found an empty space, game is not a draw
                }
            }
        }
        return true; // Board is full
    }
    
    /**
     * Switches the current player from X to O or vice versa
     */
    private void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }
    
    /**
     * Gets and validates player input for their move
     * @return an array containing [row, col] for the player's move
     */
    private int[] getPlayerMove() {
        int row = -1;
        int col = -1;
        boolean validInput = false;
        
        while (!validInput) {
            try {
                System.out.print("Player " + currentPlayer + ", enter row (0-2): ");
                row = scanner.nextInt();
                
                System.out.print("Player " + currentPlayer + ", enter column (0-2): ");
                col = scanner.nextInt();
                
                // Validate the move
                if (isValidMove(row, col)) {
                    validInput = true;
                } else {
                    if (row < 0 || row >= 3 || col < 0 || col >= 3) {
                        System.out.println("Invalid input! Row and column must be between 0 and 2.");
                    } else {
                        System.out.println("Invalid move! That position is already occupied.");
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numbers only.");
                scanner.nextLine(); // Clear the invalid input
            }
        }
        
        return new int[]{row, col};
    }
    
    /**
     * Main game loop that runs the Tic Tac Toe game
     */
    public void play() {
        System.out.println("Welcome to Tic Tac Toe!");
        System.out.println("Players will take turns placing X and O on a 3x3 grid.");
        System.out.println("Enter row and column numbers (0-2) for your moves.");
        
        boolean gameOver = false;
        
        // Display the initial empty board
        displayBoard();
        
        // Game loop
        while (!gameOver) {
            // Get player's move
            int[] move = getPlayerMove();
            int row = move[0];
            int col = move[1];
            
            // Make the move
            makeMove(row, col);
            
            // Display the updated board
            displayBoard();
            
            // Check for win
            if (checkWin()) {
                System.out.println("Congratulations! Player " + currentPlayer + " wins!");
                gameOver = true;
            }
            // Check for draw
            else if (checkDraw()) {
                System.out.println("It's a draw! The game is tied.");
                gameOver = true;
            }
            // Continue game - switch player
            else {
                switchPlayer();
            }
        }
        
        System.out.println("Game Over! Thanks for playing!");
        scanner.close();
    }
    
    /**
     * Main method to start the game
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        game.play();
    }
}
