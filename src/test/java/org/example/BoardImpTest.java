package org.example;

import org.example.board.BoardImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
class BoardImpTest {

    @InjectMocks
    BoardImpl boardImp;

    @BeforeEach
    void setUp() {
        boardImp = new BoardImpl();
    }

    @Test
    void isValidMove_With_Positive_Move() {

        // Given
        int col = 1;
        int row = 2;

        // When
        boolean result = boardImp.isValidMove(row, col);
        boardImp.printBoard();
        // Then
        assertTrue(result);

    }

    @Test
    void isValidMoveWithInvalidValue() {
        assertFalse(boardImp.isValidMove(1, 4));
        assertFalse(boardImp.isValidMove(3, 1));
        assertFalse(boardImp.isValidMove(-1, -4));
    }

    @Test
    void testWithNegativeValue() {
        assertFalse(boardImp.isValidMove(-1, 0), "Invalid Move");
    }


    @Test
    void testWin_With_Diagonal() {
        // Given:
        boardImp.placeMove(0, 0, 'X');
        boardImp.placeMove(1, 1, 'X');
        boardImp.placeMove(2, 2, 'X');
        char player = 'X';

        //When
        boolean result = boardImp.checkWin(player);

        //Then
        assertTrue(result);
    }

    @Test
    void testWin_With_DiagonalTwo() {
        // Given:
        boardImp.placeMove(0, 2, 'X');
        boardImp.placeMove(1, 1, 'X');
        boardImp.placeMove(2, 0, 'X');
        char player = 'X';

        //When
        boolean result = boardImp.checkWin(player);

        //Then
        assertTrue(result);
    }

    @Test
    void testWin_With_Row() {
        // Given:
        boardImp.placeMove(0, 0, 'X');
        boardImp.placeMove(0, 1, 'X');
        boardImp.placeMove(0, 2, 'X');
        char player = 'X';

        //When
        boolean result = boardImp.checkWin(player);

        //Then
        assertTrue(result);
    }

    @Test
    void testWin_With_Col() {
        // Given:
        boardImp.placeMove(0, 0, 'X');
        boardImp.placeMove(1, 0, 'X');
        boardImp.placeMove(2, 0, 'X');
        char player = 'X';

        //When
        boolean result = boardImp.checkWin(player);

        //Then
        assertTrue(result);
    }

    @Test
    void testWin_With_Invalid() {
        // Given:
        boardImp.placeMove(0, 0, 'X');
        boardImp.placeMove(0, 1, 'O');
        boardImp.placeMove(0, 2, 'X');
        boardImp.placeMove(1, 0, 'O');
        boardImp.placeMove(1, 1, 'O');
        boardImp.placeMove(1, 2, 'X');
        boardImp.placeMove(2, 0, 'X');
        boardImp.placeMove(2, 1, 'X');
        boardImp.placeMove(2, 2, 'O');
        char player = 'X';

        //When
        boolean result = boardImp.checkWin(player);

        //Then
        assertFalse(result);
    }

    @Test
    void testIsFull() {
        //Given
        int count = 9;

        //When
        boolean result = boardImp.isFull(count);

        //Then
        assertTrue(result);
    }


    @Test
    void testIsFull_NotFull() {

        //Given
        int count = 6;

        //When
        boolean result = boardImp.isFull(count);

        //Then
        assertFalse(result);
    }

}