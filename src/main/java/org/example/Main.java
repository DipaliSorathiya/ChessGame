package org.example;

import org.example.Controller.ConcreteGames.ChessGame;
import org.example.UtilityClasses.Player;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {

        Player player1 = new Player("Player1",true);
        Player player2 = new Player("Player2",false);

        ChessGame chessGame = new ChessGame(player1,player2);

        chessGame.start();
    }
}