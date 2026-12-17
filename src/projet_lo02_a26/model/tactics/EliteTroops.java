package projet_lo02_a26.model.tactics;

import projet_lo02_a26.model.*;

public abstract class EliteTroops extends SpecialCard {
    protected Color chosenColor;
    protected int chosenValue;

    public int getChosenValue() {
        return chosenValue;
    }

    public Color getChosenColor() {
        return chosenColor;
    }

    public EliteTroops(String label) {
        super(label);
    }

    protected abstract int[] getAllowedValues();

    @Override
    public void applyEffect(Game game, Player player) {
        this.chosenColor = player.chooseColor();
        int[] allowed = getAllowedValues();
        this.chosenValue = player.chooseValue(allowed);

    }

    @Override
    public boolean isPlayableOnStone() {
        return true;
    }
}
