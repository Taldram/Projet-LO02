package projet_lo02_a26.model.strategy;

import projet_lo02_a26.model.*;

import java.util.ArrayList;

public class RandomStrategy implements PlayStrategy {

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
}
