package projet_lo02_a26.model.tactics;

import projet_lo02_a26.model.*;
import java.util.ArrayList;
import java.util.List;

public class Banshee extends Ruses {
    public Banshee() {
        super("Banshee");
    }

    @Override
    public void applyEffect(Game game, Player player) {
        Player opponent = game.getOpponent();
        List<Stone> validStones = new ArrayList<>();

        for (Stone stone : game.getStones()) {
            if (!stone.isClaimed() && !stone.getCards(opponent).isEmpty()) {
                validStones.add(stone);
            }
        }

        if (validStones.isEmpty()) {
            return;
        }

        Stone targetStone = player.chooseStoneFromList(validStones);
        Card targetCard = player.chooseCardFromList(targetStone.getCards(opponent));

        if (targetStone != null && targetCard != null) {
            targetStone.removeCard(opponent, targetCard);
            game.getDiscardPile().add(targetCard);
            game.getDiscardPile().add(this);
        }
    }
}
