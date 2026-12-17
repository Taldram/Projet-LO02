package projet_lo02_a26.model.tactics;

import projet_lo02_a26.model.*;

public class Recruiter extends Ruses {
    public Recruiter() {
        super("Recruiter");
    }

    @Override
    public void applyEffect(Game game, Player player) {

        //Draw up to 3 cards from either deck
        for (int i = 0; i < 3; i++) {
            if (game.getClanDeck().isEmpty() && game.getTacticDeck().isEmpty()) {
                break;
            }
            Deck chosenDeck = player.chooseDeckToDraw(game);
            if (chosenDeck != null && !chosenDeck.isEmpty()) {
                player.drawCard(chosenDeck);
            }
        }

        //Return 2 cards from hand to the bottom of their corresponding decks
        for (int i = 0; i < 2; i++) {
            if (player.getHand().isEmpty()) {
                break;
            }
            Card toReturn = player.chooseCardFromList(player.getHand());
            if (toReturn != null) {
                player.getHand().remove(toReturn);
                if (toReturn instanceof SpecialCard) {
                    game.getTacticDeck().placeAtBottom(toReturn);
                } else {
                    game.getClanDeck().placeAtBottom(toReturn);
                }
            }
        }

        game.getDiscardPile().add(this);
    }
}
