package projet.lo02.a26.model;

/** Carte clan définie par une couleur et une valeur (1 à 9). */
public class ClanCard extends Card {

    private Color color;
    private int value;

    /**
     * @param color couleur de la carte
     * @param value valeur entre 1 et 9
     */
    public ClanCard(Color color, int value) {
        super(color + " " + value);
        if (color == null) {
            throw new IllegalArgumentException("Color cannot be null");
        }
        if (value < 1 || value > 9) {
            throw new IllegalArgumentException("Value must be between 1 and 9");
        }
        this.color = color;
        this.value = value;
    }

    /** @return la couleur de la carte */
    public Color getColor() {
        return color;
    }

    /** @return la valeur de la carte (1 à 9) */
    public int getValue() {
        return value;
    }
}
