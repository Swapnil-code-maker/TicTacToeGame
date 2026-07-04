package com.pinnacle.tictactoe.model;

/**
 * Represents a single move on the board, identified by its row and column.
 *
 * @param row the zero-based row index
 * @param col the zero-based column index
 */
public record Move(int row, int col) {
}
