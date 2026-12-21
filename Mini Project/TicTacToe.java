import java.util.Scanner;
import java.util.Random;
public class TicTacToe {
    static char[][] board = new char[3][3];
    // Initialize board
    static void initialize() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }
    // Display board
    static void display() {
        System.out.println("\nTIC TAC TOE");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
    // Player move
    static void playerMove(Scanner sc) {
        int row, col;
        while (true) {
            System.out.print("Enter row (1-3): ");
            row = sc.nextInt() - 1;
            System.out.print("Enter column (1-3): ");
            col = sc.nextInt() - 1;
            if (row >= 0 && row < 3 &&
                col >= 0 && col < 3 &&
                board[row][col] == '-') {

                board[row][col] = 'X';
                break;
            }
            System.out.println("Invalid move! Try again.");
        }
    }
    // Computer move
    static void computerMove() {
        Random r = new Random();
        int row, col;

        do {
            row = r.nextInt(3);
            col = r.nextInt(3);
        } while (board[row][col] != '-');

        board[row][col] = 'O';
        System.out.println("Computer played!");
    }
    // Check winner
    static boolean checkWinner(char player) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player)
                return true;
            if (board[0][i] == player &&
                board[1][i] == player &&
                board[2][i] == player)
                return true;
        }
        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player)
            return true;
        if (board[0][2] == player &&
            board[1][1] == player &&
            board[2][0] == player)
            return true;
        return false;
    }
    // Check draw
    static boolean checkDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-')
                    return false;
            }
        }
        return true;
    }
    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        initialize();
        while (true) {
            display();
            System.out.println("\nYour Turn (X)");
            playerMove(sc);
            if (checkWinner('X')) {
                display();
                System.out.println("Congratulations! You Win.");
                break;
            }
            if (checkDraw()) {
                display();
                System.out.println("Match Draw!");
                break;
            }
            computerMove();
            if (checkWinner('O')) {
                display();
                System.out.println("Computer Wins!");
                break;
            }
            if (checkDraw()) {
                display();
                System.out.println("Match Draw!");
                break;
            }
        }
        sc.close();
    }
}