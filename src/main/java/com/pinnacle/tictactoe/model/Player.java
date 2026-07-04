package com.pinnacle.tictactoe.model;

/**
 * Represents a participant in the game. Encapsulates the player's name,
 * their assigned mark (X or O), and their running score.
 * Serves as the base class for {@code ComputerPlayer}.
 */
public class Player {

    private final String name;
    private final Mark mark;
    private int score;

    public Player(String name, Mark mark) {
        this.name = name;
        this.mark = mark;
        this.score = 0;
    }

    public String getName() {
        return name;
    }

    public Mark getMark() {
        return mark;
    }

    public int getScore() {
        return score;
    }

    public void incrementScore() {
        score++;
    }

    public void resetScore() {
        score = 0;
    }
}
