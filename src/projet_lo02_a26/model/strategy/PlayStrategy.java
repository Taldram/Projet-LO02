package projet_lo02_a26.model.strategy;

import projet_lo02_a26.model.*;

import java.util.List;

public interface PlayStrategy {

    Card chooseCardToPlay(AIPlayer player, Game game);

    Stone chooseTargetStone(AIPlayer player, Game game);

    Color chooseColor();

    int chooseValue(int[] allowedValues);

    Stone chooseStoneFromList(List<Stone> validStones);

    Card chooseCardFromList(List<Card> validCards);

    boolean chooseKeepOrDiscard();

    Deck chooseDeckToDraw(Game game);

}
