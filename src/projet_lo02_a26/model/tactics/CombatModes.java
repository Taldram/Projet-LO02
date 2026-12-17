package projet_lo02_a26.model.tactics;

import projet_lo02_a26.model.*;

public abstract class CombatModes extends SpecialCard {
    protected Stone targetStone;

    public void setTargetStone(Stone targetStone) {
        this.targetStone = targetStone;
    }

    public CombatModes(String label) {
        super(label);
    }

    @Override
    public abstract void applyEffect(Game game, Player player);

    @Override
    public boolean isPlayableOnStone() {
        return true;
    }
}
