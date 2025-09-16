package org.example.UtilityClasses;

import org.example.Controller.BoardGames;

public class Player {

    private String name;
    private  boolean isWhiteSide;

    public Player(String name, boolean isWhiteSide) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isWhiteSide() {
        return isWhiteSide;
    }
}
