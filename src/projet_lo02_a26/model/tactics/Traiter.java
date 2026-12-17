package projet_lo02_a26.model.tactics;

import projet_lo02_a26.model.*;

import java.util.ArrayList;
import java.util.List;

public class Traiter extends Ruses{
    public Traiter() {
        super("Traiter");
    }

    @Override
    public void applyEffect(Game game, Player player) {
        Player opponent = game.getOpponent();
        List<Stone> validSourceStones = new ArrayList<>();
        List<Stone> validDestinationStones = new ArrayList<>();
        List<Card> validCards = new ArrayList<>();

        //Searching for source and destination stones that fit the criterias
        for (Stone stone : game.getStones()) {
            boolean hasClanCard = false;
            for (Card c : stone.getCards(opponent)) {
                if (c instanceof ClanCard) {
                    hasClanCard = true;
                    break;
                }
            }
            if (!stone.isClaimed() && hasClanCard) {
                validSourceStones.add(stone);
            }

            if (!stone.isClaimed() && stone.getCards(player).size() < stone.getMaxCardsPerSide()) {
                validDestinationStones.add(stone);
            }
        }

        //Checking conformity
        if (validSourceStones.isEmpty() || validDestinationStones.isEmpty()) {
            return;
        }

        //Player chooses the source stone
        Stone sourceStone = player.chooseStoneFromList(validSourceStones);

        //Filtering clanCards from the opponent's cards
        for (Card card : sourceStone.getCards(opponent)) {
            if  (card instanceof ClanCard) {
                validCards.add(card);
            }
        }

        //Choosing the stolen card and destination stone
        Card stolenCard = player.chooseCardFromList(validCards);
        Stone destStone = player.chooseStoneFromList(validDestinationStones);

        //Removing card from opponent's side and adding it to ours
        sourceStone.removeCard(opponent, stolenCard);
        destStone.addCard(stolenCard, player);

        game.getDiscardPile().add(this);
    }
}
