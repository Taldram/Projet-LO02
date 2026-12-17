package projet_lo02_a26;

import projet_lo02_a26.model.Card;
import projet_lo02_a26.model.ClanCard;
import projet_lo02_a26.model.Color;
import projet_lo02_a26.model.Game;
import projet_lo02_a26.model.Player;
import projet_lo02_a26.model.Stone;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Game game = null;

        System.out.println("1. New Game  2. Resume Saved Game \nType '-1' when asked an index of your hand to save the game and quit.2");
        int choice = scanner.nextInt();

        if (choice == 2) {
            game = Game.loadGame("save.ser");
        }

        if (game == null) {
            game = Game.getInstance();
            game.startGame();
        }

        game.playGame();
    }
}

