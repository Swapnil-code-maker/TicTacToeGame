package com.pinnacle.tictactoe.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the 3x3 Tic-Tac-Toe board and encapsulates all rules for
 * placing marks, detecting a winner, and checking for a draw.
 */
public class Board {

    public static final int SIZE = 3;

    private final Mark[][] grid;

    public Board() {
        this.grid = new Mark[SIZE][SIZE];
        reset();
    }

    /**
     * Clears the board so every cell is empty again.
     */
    public final void reset() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                grid[row][col] = Mark.EMPTY;
            }
        }
    }

    /**
     * Attempts to place the given mark at the specified cell.
     *
     * @return true if the move was legal and applied, false otherwise
     */
    public boolean placeMark(int row, int col, Mark mark) {
        if (!isValidCell(row, col) || grid[row][col] != Mark.EMPTY) {
            return false;
        }
        grid[row][col] = mark;
        return true;
    }

    public boolean isValidCell(int row, int col) {
        return row >= 0 && row < SIZE && col >= 0 && col < SIZE;
    }

    public boolean isCellEmpty(int row, int col) {
        return isValidCell(row, col) && grid[row][col] == Mark.EMPTY;
    }

    public Mark getMark(int row, int col) {
        return grid[row][col];
    }

    /**
     * @return true if every cell on the board is occupied
     */
    public boolean isFull() {
        for (Mark[] row : grid) {
            for (Mark cell : row) {
                if (cell == Mark.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Checks all rows, columns, and diagonals for a winning line.
     *
     * @return the winning Mark, or Mark.EMPTY if there is no winner yet
     */
    public Mark checkWinner() {
        for (int i = 0; i < SIZE; i++) {
            if (isWinningLine(grid[i][0], grid[i][1], grid[i][2])) {
                return grid[i][0];
            }
            if (isWinningLine(grid[0][i], grid[1][i], grid[2][i])) {
                return grid[0][i];
            }
        }
        if (isWinningLine(grid[0][0], grid[1][1], grid[2][2])) {
            return grid[0][0];
        }
        if (isWinningLine(grid[0][2], grid[1][1], grid[2][0])) {
            return grid[0][2];
        }
        return Mark.EMPTY;
    }

    private boolean isWinningLine(Mark first, Mark second, Mark third) {
        return first != Mark.EMPTY && first == second && second == third;
    }

    /**
     * @return true if the game has ended, either by a win or a full board
     */
    public boolean isGameOver() {
        return checkWinner() != Mark.EMPTY || isFull();
    }

    /**
     * @return a deep copy of this board, useful for AI look-ahead simulations
     */
    public Board copy() {
        Board copy = new Board();
        for (int row = 0; row < SIZE; row++) {
            System.arraycopy(this.grid[row], 0, copy.grid[row], 0, SIZE);
        }
        return copy;
    }

    /**
     * @return the list of every currently empty cell, as {row, col} pairs
     */
    public List<int[]> getEmptyCells() {
        List<int[]> emptyCells = new ArrayList<>();
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (grid[row][col] == Mark.EMPTY) {
                    emptyCells.add(new int[]{row, col});
                }
            }
        }
        return emptyCells;
    }
}
