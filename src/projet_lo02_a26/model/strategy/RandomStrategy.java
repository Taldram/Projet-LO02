package projet_lo02_a26.model.strategy;

import projet_lo02_a26.model.*;

import java.util.ArrayList;
import java.util.List;

public class RandomStrategy implements PlayStrategy {

    private static final long serialVersionUID = 1L;


    @Override
    public Card chooseCardToPlay(AIPlayer player, Game game) {
        if (player.getHand().isEmpty()) {
            return null;
        }

        return player.getHand().get((int) (Math.random() * player.getHand().size()));
    }

    @Override
    public Stone chooseTargetStone(AIPlayer player, Game game) {
        ArrayList<Stone> validStones = new ArrayList<>();
        for (Stone stone : game.getStones()) {
            if (!stone.isClaimed() && stone.getCards(player).size() < stone.getMaxCardsPerSide()) {
                validStones.add(stone);
            }
        }
        if (validStones.isEmpty()) {
            return null;
        }

        return validStones.get((int) (Math.random() * validStones.size()));
    }

    @Override
    public Color chooseColor() {
        Color[] colors = Color.values();
        return colors[(int) (Math.random() * colors.length)];
    }

    @Override
    public int chooseValue(int[] allowedValues) {
        if (allowedValues == null || allowedValues.length == 0) {
            return 0;
        }
        return allowedValues[(int) (Math.random() * allowedValues.length)];
    }

    @Override
    public Stone chooseStoneFromList(List<Stone> validStones) {
        if (validStones.isEmpty()) {
            return null;
        }

        return validStones.get((int) (Math.random() * validStones.size()));
    }

    @Override
    public Card chooseCardFromList(List<Card> validCards) {
        if (validCards.isEmpty()) {
            return null;
        }

        return validCards.get((int) (Math.random() * validCards.size()));
    }

    @Override
    public boolean chooseKeepOrDiscard() {
        return true;
    }

    @Override
    public Deck chooseDeckToDraw(Game game) {
        boolean clanEmpty = game.getClanDeck().isEmpty();
        boolean tacticEmpty = game.getTacticDeck().isEmpty();

        if (clanEmpty && tacticEmpty) {
            return null;
        }
        if (clanEmpty) {
            return game.getTacticDeck();
        }
        if (tacticEmpty) {
            return game.getClanDeck();
        }

        return Math.random() < 0.5 ? game.getClanDeck() : game.getTacticDeck();
    }

}
