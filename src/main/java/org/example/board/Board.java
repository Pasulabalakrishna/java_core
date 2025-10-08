package org.example.board;

public interface Board {
    void printBoard();

    boolean isValidMove(int row, int col);

    boolean checkWin(char player);

    void placeMove(int row, int col, char currentPlayer);

    boolean isFull(int count);
}
