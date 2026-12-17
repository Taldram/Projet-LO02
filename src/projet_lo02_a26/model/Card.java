package projet_lo02_a26.model;

import java.io.Serializable;
/** Représente une carte du jeu. */
public abstract class Card implements Serializable{

    private String label;

    private static final long serialVersionUID = 1L;

    /** @param label le label de la carte */
    public Card(String label) {
        this.label = label;
    }

    /** @return le label de la carte */
    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}
