package projet_lo02_a26.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.io.Serializable;

/** Pioche de cartes. */
public class Deck implements Serializable{

    private List<Card> cards;

    private static final long serialVersionUID = 1L;

    /** Crée une pioche contenant les 54 cartes Clan. */
    public Deck() {
        cards = new ArrayList<>();
        for (int value = 1; value <= 9; value++) {
            for (Color color : Color.values()) {
                cards.add(new ClanCard(color, value));
            }
        }
    }

    /** @param cards liste initiale de cartes */
    public Deck(List<Card> cards) {
        this.cards = new ArrayList<>(cards);
    }

    /** Mélange la pioche. */
    public void shuffle() {
        Collections.shuffle(cards);
    }

    /** @return la carte du dessus, ou null si la pioche est vide */
    public Card draw() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.remove(0);
    }

    /**
     * Place une carte sous la pioche.
     * @param card carte à ajouter
     */
    public void placeAtBottom(Card card) {
        if (card != null) {
            cards.add(card);
        }
    }

    /** @return true si la pioche est vide */
    public boolean isEmpty() {
        return cards.isEmpty();
    }
}
