package com.pinnacle.tictactoe.service;

import com.pinnacle.tictactoe.model.Board;
import com.pinnacle.tictactoe.model.Mark;
import com.pinnacle.tictactoe.model.Move;

/**
 * Defines the contract for a computer opponent's decision-making logic.
 * Different implementations provide Easy, Medium, and Hard difficulty behavior.
 */
public interface AIStrategy {

    /**
     * Calculates the next move for the computer player.
     *
     * @param board         the current state of the board
     * @param aiMark        the mark used by the computer
     * @param opponentMark  the mark used by the human opponent
     * @return the chosen move, or null if no move is available
     */
    Move findBestMove(Board board, Mark aiMark, Mark opponentMark);
}
