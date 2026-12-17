package projet_lo02_a26.model.strategy;

import projet_lo02_a26.model.*;
import projet_lo02_a26.model.tactics.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Smart AI strategy that prioritizes strong combinations and near-complete stones. */
public class SmartStrategy implements PlayStrategy {

    private static final long serialVersionUID = 1L;
    private final Random random = new Random();

    @Override
    public Card chooseCardToPlay(AIPlayer player, Game game) {
        List<Card> hand = player.getHand();
        if (hand.isEmpty()) {
            return null;
        }

        Player opponent = game.getOpponent();
        Card bestClan = null;
        int bestValue = -1;
        Card playableTactic = null;

        for (Card card : hand) {
            if (card instanceof ClanCard clanCard) {
                if (clanCard.getValue() > bestValue) {
                    bestValue = clanCard.getValue();
                    bestClan = clanCard;
                }
            } else if (card instanceof SpecialCard && player.canPlayTactic(opponent)) {
                playableTactic = card;
            }
        }

        // Play a tactic occasionally if allowed, otherwise play the highest ClanCard
        if (playableTactic != null && random.nextDouble() < 0.35) {
            return playableTactic;
        }
        return bestClan != null ? bestClan : hand.get(0);
    }

    @Override
    public Stone chooseTargetStone(AIPlayer player, Game game) {
        List<Stone> validStones = new ArrayList<>();
        for (Stone stone : game.getStones()) {
            if (!stone.isClaimed() && stone.getCards(player).size() < stone.getMaxCardsPerSide()) {
                validStones.add(stone);
            }
        }

        if (validStones.isEmpty()) {
            return null;
        }

        // Prefer stones closest to completion (e.g., 2 cards already placed)
        Stone bestStone = validStones.get(0);
        int bestCount = -1;

        for (Stone stone : validStones) {
            int count = stone.getCards(player).size();
            if (count > bestCount) {
                bestCount = count;
                bestStone = stone;
            }
        }

        return bestStone;
    }

    @Override
    public Color chooseColor() {
        Color[] colors = Color.values();
        return colors[random.nextInt(colors.length)];
    }

    @Override
    public int chooseValue(int[] allowedValues) {
        if (allowedValues == null || allowedValues.length == 0) {
            return 1;
        }
        // Greedy: pick the highest allowed value
        int max = allowedValues[0];
        for (int v : allowedValues) {
            if (v > max) {
                max = v;
            }
        }
        return max;
    }

    @Override
    public Stone chooseStoneFromList(List<Stone> validStones) {
        if (validStones == null || validStones.isEmpty()) {
            return null;
        }
        return validStones.get(random.nextInt(validStones.size()));
    }

    @Override
    public Card chooseCardFromList(List<Card> validCards) {
        if (validCards == null || validCards.isEmpty()) {
            return null;
        }
        // Prefer targeting the highest-value ClanCard
        Card best = validCards.get(0);
        int bestValue = -1;
        for (Card c : validCards) {
            if (c instanceof ClanCard clan && clan.getValue() > bestValue) {
                bestValue = clan.getValue();
                best = c;
            }
        }
        return best;
    }

    @Override
    public boolean chooseKeepOrDiscard() {
        // Prefer keeping/moving cards rather than discarding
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

        // Draw from Tactic deck ~30% of the time, otherwise build combinations with Clan cards
        return random.nextDouble() < 0.30 ? game.getTacticDeck() : game.getClanDeck();
    }
}
