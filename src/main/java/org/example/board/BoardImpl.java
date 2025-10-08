package org.example.board;


public class BoardImpl implements Board {
    private static final int SIZE = 3;
    char[][] board;

    public BoardImpl() {
        board = new char[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = '-';
            }
        }
    }

    @Override
    public void printBoard() {
        for (char[] row : board) {
            for (char cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }

    @Override
    public boolean isValidMove(int row, int col) {
        return (row >= 0 && row < SIZE && col >= 0 && col < SIZE && board[row][col] == '-');
    }

    @Override
    public boolean checkWin(char player) {
        printBoard();
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                    (board[0][i] == player && board[1][i] == player && board[2][i] == player)) {
                return true;
            }
        }
        return (board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
                (board[0][2] == player && board[1][1] == player && board[2][0] == player);
    }

    @Override
    public void placeMove(int row, int col, char currentPlayer) {
        board[row][col] = currentPlayer;
    }

    @Override
    public boolean isFull(int count) {
        return count == SIZE * SIZE;
    }

}
