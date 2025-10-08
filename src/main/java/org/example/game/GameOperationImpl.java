package org.example.game;

import org.example.board.Board;
import org.example.board.BoardImpl;

import java.util.Scanner;

public class GameOperationImpl implements GameOperation {

    Board board;

    Scanner sc = new Scanner(System.in);

    public GameOperationImpl() {
        board = new BoardImpl();
    }

    public void start() {
        char currentPlayer = choosePlayer();
        int count = 0;
        int invalidMoveCount = 0;
        while (true) {
            board.printBoard();

            System.out.println("Player " + currentPlayer + ", enter row (0-2) and column (0-2): ");
            int row = sc.nextInt();
            int col = sc.nextInt();

            if (board.isValidMove(row, col)) {
                board.placeMove(row, col, currentPlayer);
                count++;

                if (isGameOver(currentPlayer, count)) {
                    break;
                }
                currentPlayer = switchPlayer(currentPlayer);
            } else {
                System.out.println("Invalid Move");

            }
        }
    }

    public char choosePlayer() {
        System.out.println("Choose Player \n 1. X \n 2. O");
        return sc.nextInt() == 1 ? 'X' : 'O';
    }


    public boolean isGameOver(char player, int count) {
        if (count >= 5 && board.checkWin(player)) {
            board.printBoard();
            System.out.println("Player-" + player + " Win!");
            return true;
        }
        if (board.isFull(count)) {
            board.printBoard();
            System.out.println("Match is Draw");
            return true;
        }
        return false;
    }

    public char switchPlayer(char player) {
        return player == 'X' ? 'O' : 'X';
    }

}
