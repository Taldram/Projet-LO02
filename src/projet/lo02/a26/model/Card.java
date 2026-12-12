package projet.lo02.a26.model;

/** Représente une carte du jeu. */
public abstract class Card {

    private String label;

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
