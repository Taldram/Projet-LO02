package projet_lo02_a26;

import projet_lo02_a26.model.Card;
import projet_lo02_a26.model.ClanCard;
import projet_lo02_a26.model.Color;
import projet_lo02_a26.model.Game;
import projet_lo02_a26.model.Player;
import projet_lo02_a26.model.Stone;

public class Main {

    public static void main(String[] args) {


        /** C'est que des tests en dessous tu peux virer */

        Game game = Game.getInstance();
        game.startGame();
        game.playGame();
    }
}
