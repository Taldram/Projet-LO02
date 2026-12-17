package projet_lo02_a26.model.tactics;

import projet_lo02_a26.model.*;

public class Scout extends EliteTroops {

    public Scout() {
        super("Scout");
    }

    @Override
    protected int[] getAllowedValues() {
        return new int[]{1};
    }
}
