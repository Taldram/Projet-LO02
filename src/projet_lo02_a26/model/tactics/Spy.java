package projet_lo02_a26.model.tactics;

public class Spy extends EliteTroops{
    public Spy() {
        super("Spy");
    }

    @Override
    protected int[] getAllowedValues() {
        return new int[]{7};
    }
}
