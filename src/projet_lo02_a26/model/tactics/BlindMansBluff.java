package projet_lo02_a26.model.tactics;

import projet_lo02_a26.model.Game;
import projet_lo02_a26.model.Player;

public class BlindMansBluff extends CombatModes{
    public BlindMansBluff() {
        super("Blind Man's Bluff");
    }

    @Override
    public void applyEffect(Game game, Player player) {
        targetStone.setBlindManBluffActive(true);
    }
}
