package projet_lo02_a26.model.tactics;

import projet_lo02_a26.model.Game;
import projet_lo02_a26.model.Player;

public class MudFight extends CombatModes{
    public MudFight() {
        super("Mud Fight");
    }

    @Override
    public void applyEffect(Game game, Player player) {
        targetStone.setMaxCardsPerSide(4);
    }
}
