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

        Player p1 = game.getPlayers().get(0);
        Player p2 = game.getPlayers().get(1);

        System.out.println("Main J1 : " + p1.getHand());
        System.out.println("Main J2 : " + p2.getHand());

        // Test poser une carte sur la borne 1 et repiocher
        Stone stone1 = game.getStones().get(0);
        Card card1 = p1.getHand().get(0);
        System.out.println("\nJ1 joue " + card1 + " sur borne 1 : " + p1.playCard(card1, stone1));
        p1.drawCard(game.getClanDeck());
        System.out.println("Borne 1 (J1) : " + stone1.getCards(p1));
        System.out.println("Taille main J1 après pioche : " + p1.getHand().size());

        // Test combinaisons
        Stone stone2 = game.getStones().get(1);
        stone2.addCard(new ClanCard(Color.RED, 5), p1);
        stone2.addCard(new ClanCard(Color.RED, 3), p1);
        stone2.addCard(new ClanCard(Color.RED, 4), p1);

        stone2.addCard(new ClanCard(Color.RED, 6), p2);
        stone2.addCard(new ClanCard(Color.BLUE, 6), p2);
        stone2.addCard(new ClanCard(Color.GREEN, 6), p2);

        System.out.println("\nCombo J1 borne 2 : " + stone2.evaluateCombination(stone2.getCards(p1)));
        System.out.println("Combo J2 borne 2 : " + stone2.evaluateCombination(stone2.getCards(p2)));
        System.out.println("J2 tente de claim : " + p2.claim(stone2));
        System.out.println("J1 tente de claim : " + p1.claim(stone2));
        System.out.println("Propriétaire borne 2 : Joueur " + stone2.getOwner().getRole());
    }
}
