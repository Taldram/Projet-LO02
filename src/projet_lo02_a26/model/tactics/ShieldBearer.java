package projet_lo02_a26.model.tactics;

public class ShieldBearer extends EliteTroops {
    public ShieldBearer() {
        super("ShieldBearer");
    }

    @Override
    protected int[] getAllowedValues() {
        return new int[]{1, 2, 3};
    }
}
