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
            played = this.playCard(chosencard, chosenStone);
            if (played) {
                System.out.println("Player " + this.getRole() + " played " + chosencard + " on Stone " + chosenStone.getId());
            }

        }

        //Check if there are some claimable Stones
        for (Stone stone : stones){
            if (this.claim(stone)){
                System.out.println("Player " + this.getRole() + " claimed Stone " + stone.getId() + " !");
            }
        }

        //Draw a card
        if (!game.getClanDeck().isEmpty()){
            this.drawCard(game.getClanDeck());
        }
    }

}
