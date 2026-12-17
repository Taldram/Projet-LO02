package projet_lo02_a26.model;

public abstract class SpecialCard extends Card {

    public SpecialCard(String label) {
        super(label);
    }

    public abstract void applyEffect(Game game, Player player);

    public abstract boolean isPlayableOnStone();
}
