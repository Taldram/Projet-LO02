package projet_lo02_a26.model.tactics;

public class Joker extends EliteTroops{
    public Joker() {
        super("Joker");
    }

    @Override
    protected int[] getAllowedValues() {
        return new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9};
    }
}
