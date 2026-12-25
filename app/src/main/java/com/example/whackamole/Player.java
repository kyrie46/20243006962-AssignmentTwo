package com.example.whackamole;

import java.io.Serializable;

/**
 * Stores the player information submitted after a game.
 */
public class Player implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String playerName;
    private final int playerAvatar;
    private final int playerScore;

    public Player(String playerName, int playerAvatar, int playerScore) {
        this.playerName = playerName;
        this.playerAvatar = playerAvatar;
        this.playerScore = playerScore;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}
