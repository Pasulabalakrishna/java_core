package org.example;


import org.example.game.GameOperationImpl;

public class TicTacToe {


    public static void main(String[] args) {
        GameOperationImpl game = new GameOperationImpl();
        game.start();
    }
}