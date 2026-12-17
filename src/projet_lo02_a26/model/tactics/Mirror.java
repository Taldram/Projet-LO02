package projet_lo02_a26.model.tactics;

import projet_lo02_a26.model.*;

public class Mirror extends EliteTroops {

    public Mirror() {
        super("Mirror");
    }

    @Override
    protected int[] getAllowedValues() {
        // Not used directly since Miroir copies the opponent's last card value
        return new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9};
    }

    @Override
    public void applyEffect(Game game, Player player) {
        //Always let the player choose the color
        this.chosenColor = player.chooseColor();

        //Copy the value of the opponent's last played card
        Card lastCard = game.getLastPlayedCard();
        if (lastCard instanceof ClanCard clanCard) {
            this.chosenValue = clanCard.getValue();
        } else if (lastCard instanceof EliteTroops elite) {
            this.chosenValue = elite.getChosenValue();
        } else {
            // Fallback if no numbered card has been played yet
            this.chosenValue = player.chooseValue(getAllowedValues());
        }
    }
}
