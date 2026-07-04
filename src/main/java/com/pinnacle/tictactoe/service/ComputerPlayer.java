package com.pinnacle.tictactoe.service;

import com.pinnacle.tictactoe.model.Board;
import com.pinnacle.tictactoe.model.Difficulty;
import com.pinnacle.tictactoe.model.Mark;
import com.pinnacle.tictactoe.model.Move;
import com.pinnacle.tictactoe.model.Player;

/**
 * Represents the computer-controlled opponent. Extends {@link Player} and
 * delegates move selection to the {@link AIStrategy} matching the chosen
 * {@link Difficulty}.
 */
public class ComputerPlayer extends Player {

    private final AIStrategy strategy;

    public ComputerPlayer(String name, Mark mark, Difficulty difficulty) {
        super(name, mark);
        this.strategy = createStrategy(difficulty);
    }

    private AIStrategy createStrategy(Difficulty difficulty) {
        return switch (difficulty) {
            case EASY -> new EasyAIStrategy();
            case MEDIUM -> new MediumAIStrategy();
            case HARD -> new HardAIStrategy();
        };
    }

    /**
     * Asks the underlying AI strategy to decide the next move.
     */
    public Move decideMove(Board board, Mark opponentMark) {
        return strategy.findBestMove(board, getMark(), opponentMark);
    }
}
