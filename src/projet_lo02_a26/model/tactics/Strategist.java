package projet_lo02_a26.model.tactics;

import projet_lo02_a26.model.*;

import java.util.ArrayList;
import java.util.List;

public class Strategist extends Ruses{
    public Strategist() {
        super("Strategist");
    }

    @Override
    public void applyEffect(Game game, Player player) {
        List<Stone> validSourceStones = new ArrayList<>();
        List<Stone> validDestinationStones = new ArrayList<>();

        //Searching for source stones that fit the criterias
        for (Stone stone : game.getStones()) {
            if (!stone.isClaimed() && !stone.getCards(player).isEmpty()) {
                validSourceStones.add(stone);
            }
        }

        if  (validSourceStones.isEmpty()) { return; }

        //Choosing the source stone and the card to move
        Stone sourceStone = player.chooseStoneFromList(validSourceStones);
        Card chosenCard = player.chooseCardFromList(sourceStone.getCards(player));

        //Searching for valid destination stones
        for (Stone stone : game.getStones()) {
            if (stone !=sourceStone && stone.getCards(player).size() < stone.getMaxCardsPerSide() || !stone.isClaimed()) {
                validDestinationStones.add(stone);
            }
        }

        sourceStone.removeCard(player, chosenCard);

        //Choosing between discard and moving, and executing
        if (!validDestinationStones.isEmpty() && player.chooseKeepOrDiscard()) {
            Stone destStone = player.chooseStoneFromList(validDestinationStones);
            destStone.addCard(chosenCard, player);
        } else {
            game.getDiscardPile().add(chosenCard);
        }


        game.getDiscardPile().add(this);
    }
}
