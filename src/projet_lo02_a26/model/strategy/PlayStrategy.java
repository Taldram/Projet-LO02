package projet_lo02_a26.model.strategy;

import projet_lo02_a26.model.*;

public interface PlayStrategy {

    Card chooseCardToPlay(AIPlayer player, Game game);

    Stone chooseTargetStone(AIPlayer player, Game game);
}
