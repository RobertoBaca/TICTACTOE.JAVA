import java.util.Scanner;
import java.util.Random;

public class TicTacToeAI {
    public static char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };
    public static char player;
    public static char computer;
    public static Scanner scanner = new Scanner(System.in);
    public static Random random = new Random();
    public static int playerWins = 0;
    public static int computerWins = 0;
    public static int ties = 0;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Welcome to Tic-Tac-Toe!");
        chooseSymbol();
        boolean playAgain = true;

        while (playAgain) {
            resetBoard();
            boolean gameEnded = false;
            boolean playerTurn = chooseFirstTurn();

            printBoard();

            while (!gameEnded) {
                if (playerTurn) {
                    playerMove();
                    printBoard();
                    if (checkWin(player)) {
                        System.out.println("Congratulations! You won!");
                        playerWins++;
                        gameEnded = true;
                        break;
                    }
                } else {
                    System.out.println("Computer's turn (" + computer + ").");
                    Thread.sleep(1000); // "thinking" effect
                    computerMove();
                    printBoard();
                    if (checkWin(computer)) {
                        System.out.println("The computer wins!");
                        computerWins++;
                        gameEnded = true;
                        break;
                    }
                }

                if (isBoardFull()) {
                    System.out.println("Epic tie!");
                    ties++;
                    gameEnded = true;
                    break;
                }

                playerTurn = !playerTurn; // switch turn
            }

            System.out.println("Score: Player " + playerWins + " - Computer " + computerWins + " - Ties " + ties);
            System.out.println("Do you want to play again? (y/n): ");
            String answer = scanner.next();
            if (!answer.equalsIgnoreCase("y")) playAgain = false;
        }

        System.out.println("Thanks for playing! See you next time.");
    }

    public static void chooseSymbol() {
        System.out.println("Choose your symbol (X/O): ");
        char choice;
        while (true) {
            choice = scanner.next().toUpperCase().charAt(0);
            if (choice == 'X' || choice == 'O') break;
            System.out.println("Invalid symbol. Choose X or O:");
        }
        player = choice;
        computer = (player == 'X') ? 'O' : 'X';
        System.out.println("Player: " + player + ", Computer: " + computer);
    }

    public static boolean chooseFirstTurn() {
        System.out.println("Do you want to go first? (y/n): ");
        String answer = scanner.next();
        return answer.equalsIgnoreCase("y");
    }

    public static void resetBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = ' ';
    }

    public static void playerMove() {
        int row, col;
        int attempts = 0;
        while (true) {
            System.out.println("Your turn (" + player + "). Enter row (0-2) and column (0-2): ");
            if (scanner.hasNextInt()) {
                row = scanner.nextInt();
                if (scanner.hasNextInt()) {
                    col = scanner.nextInt();
                    if (row >= 0 && row <= 2 && col >= 0 && col <= 2) {
                        if (board[row][col] == ' ') {
                            board[row][col] = player;
                            break;
                        } else {
                            System.out.println("That cell is already occupied. Try another.");
                        }
                    } else {
                        System.out.println("Invalid row or column. Must be between 0 and 2.");
                    }
                } else {
                    System.out.println("Invalid input. Must be a number.");
                    scanner.next(); // clear invalid input
                }
            } else {
                System.out.println("Invalid input. Must be a number.");
                scanner.next(); // clear invalid input
            }
            attempts++;
            if (attempts >= 3) {
                System.out.println("Too many invalid attempts. Your turn is skipped.");
                break;
            }
        }
    }

    public static void computerMove() {
        // Try to win first
        if (tryToWinOrBlock(computer)) return;
        // Block player
        if (tryToWinOrBlock(player)) return;
        // Prioritize center
        if (board[1][1] == ' ') {
            board[1][1] = computer;
            return;
        }
        // Prioritize corners
        int[][] corners = {{0,0},{0,2},{2,0},{2,2}};
        for (int[] corner : corners) {
            if (board[corner[0]][corner[1]] == ' ') {
                board[corner[0]][corner[1]] = computer;
                return;
            }
        }
        // Random move
        int r, c;
        do {
            r = random.nextInt(3);
            c = random.nextInt(3);
        } while (board[r][c] != ' ');
        board[r][c] = computer;
    }

    public static boolean tryToWinOrBlock(char symbol) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    board[i][j] = symbol;
                    if (checkWin(symbol)) {
                        if (symbol == computer) return true; // win
                        board[i][j] = computer; // block player
                        return true;
                    }
                    board[i][j] = ' ';
                }
            }
        }
        return false;
    }

    public static void printBoard() {
        System.out.println("  0 1 2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) System.out.print("|");
            }
            System.out.println();
            if (i < 2) System.out.println("  -----");
        }
    }

    public static boolean checkWin(char symbol) {
        for (int i = 0; i < 3; i++)
            if ((board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) ||
                (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol))
                return true;
        if ((board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) ||
            (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol))
            return true;
        return false;
    }

    public static boolean isBoardFull() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ') return false;
        return true;
    }
}
