package projet_lo02_a26.model;

import projet_lo02_a26.model.strategy.PlayStrategy;
import java.util.List;

public class AIPlayer extends Player {
    private PlayStrategy strategy;

    public AIPlayer(int role, PlayStrategy strategy) {
        super(role);
        this.strategy = strategy;
    }

    public void setStrategy(PlayStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public void playTurn (Game game) {
        List<Stone> stones = game.getStones();

        //Choosing the card and the stone according to the strategy
        boolean played = false;
        while (!played){
            Card chosencard = strategy.chooseCardToPlay(this, game);
            Stone chosenStone = strategy.chooseTargetStone(this, game);

            if (chosencard == null || chosenStone == null) {
                break;
            }
            played = this.playCard(chosencard, chosenStone, game);
            if (played) {
                System.out.println("Player " + this.getRole() + " played " + chosencard + " on Stone " + chosenStone.getId());
            } else {
                game.setLastPlayedCard(chosencard);
            }
        }

        //Check if there are some claimable Stones
        for (Stone stone : stones){
            if (this.claim(stone)){
                System.out.println("Player " + this.getRole() + " claimed Stone " + stone.getId() + " !");
            }
        }

        //Draw a card
        if (game.isExtension()) {
            Deck deckToDraw = this.chooseDeckToDraw(game);
            if (deckToDraw != null && !deckToDraw.isEmpty()) {
                this.drawCard(deckToDraw);
            }
        } else {
            if (!game.getClanDeck().isEmpty()) {
                this.drawCard(game.getClanDeck());
            }
        }


    }

    @Override
    public Color chooseColor() {
        return strategy.chooseColor();
    }

    @Override
    public int chooseValue(int[] allowedValues) {
        return strategy.chooseValue(allowedValues);
    }

    @Override
    public Stone chooseStoneFromList(List<Stone> validStones) {
        return strategy.chooseStoneFromList(validStones);
    }

    @Override
    public Card chooseCardFromList(List<Card> validCards) {
        return strategy.chooseCardFromList(validCards);
    }

    @Override
    public boolean chooseKeepOrDiscard() {
        return strategy.chooseKeepOrDiscard();
    }

    @Override
    public Deck chooseDeckToDraw(Game game) {
        return strategy.chooseDeckToDraw(game);
    }


}
