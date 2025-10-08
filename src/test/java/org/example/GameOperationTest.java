package org.example;

import org.example.board.Board;
import org.example.game.GameOperationImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GameOperationTest {
    @Mock
    Board mockBoard;

    @InjectMocks
    GameOperationImpl gameOperation;

    @Mock
    Scanner mockScanner;


    @Test
    void testStart_withSuccess() {

        when(mockBoard.isValidMove(anyInt(), anyInt())).thenReturn(true);
        when(mockBoard.checkWin(anyChar())).thenReturn(false, false, false, false, true); // Win condition at last move
        when(mockBoard.isFull(anyInt())).thenReturn(false);

        gameOperation.start();

        verify(mockBoard, atLeastOnce()).placeMove(anyInt(), anyInt(), anyChar());
        verify(mockBoard, atLeastOnce()).printBoard();
    }


    @Test
    void testChoosePlayer() {

        //When
        when(mockScanner.nextInt()).thenReturn(1);

        char player = 'X';
        //Then
        assertEquals(player, gameOperation.choosePlayer());
    }

    @Test
    void testChoosePlayer_WithInvalid() {

        //When
        when(mockScanner.nextInt()).thenReturn(3);

        char player = 'O';
        //Then
        assertEquals(player, gameOperation.choosePlayer());
    }


    @Test
    void testGameOverWhenPlayerWins() {
        //Given
        char player = 'X';
        int count = 5;

        //when
        when(mockBoard.checkWin(player)).thenReturn(true);
        boolean result = gameOperation.isGameOver(player, count);

        //Then
        assertTrue(result);
    }

    @Test
    void testGameOverWhenBoardIsFull() {
        //Given
        char player = 'X';
        int count = 9;

        //when
        when(mockBoard.checkWin(player)).thenReturn(false);
        when(mockBoard.isFull(count)).thenReturn(true);
        boolean result = gameOperation.isGameOver(player, count);

        //Then
        assertTrue(result);
    }

    @Test
    void testGameNotOverWhenNoWinAndNotFull() {

        //Given
        char player = 'X';
        int count = 4;

        //When
        when(mockBoard.isFull(count)).thenReturn(false);
        boolean result = gameOperation.isGameOver(player, count);

        //Then
        assertFalse(result);

    }

    @Test
    void testSwitchPlayerFrom_X_To_O() {
        //Given
        char player = 'X';

        //When
        char result = gameOperation.switchPlayer(player);
        char expected = 'O';

        //Then
        assertEquals(expected, result);
    }

    @Test
    void switchPlayerFrom_O_To_X() {
        //Given
        char player = 'O';

        //When
        char result = gameOperation.switchPlayer(player);
        char expected = 'X';

        //Then
        assertEquals(expected, result);
    }
}