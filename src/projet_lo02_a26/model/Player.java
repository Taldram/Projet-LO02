package projet_lo02_a26.model;

import java.util.ArrayList;
import java.util.List;

/** Représente un joueur (humain ou IA). */
public abstract class Player {

    private int role;
    private int score;
    private int tacticsPlayedCount;
    private List<Card> hand;

    /** @param role identifiant du joueur */
    public Player(int role) {
        this.role = role;
        this.score = 0;
        this.tacticsPlayedCount = 0;
        this.hand = new ArrayList<>();
    }

    /** Pioche une carte dans la pioche si elle n'est pas vide.
     * @param deck pioche utilisée */
    public void drawCard(Deck deck) {
        if (deck != null && !deck.isEmpty()) {
            Card drawnCard = deck.draw();
            if (drawnCard != null) {
                hand.add(drawnCard);
            }
        }
    }

    /**
     * Pose une carte de la main sur une borne.
     * @param card carte à jouer
     * @param stone borne cible
     * @return true si la carte a bien été posée
     */
    public boolean playCard(Card card, Stone stone) {
        if (card != null && stone != null && hand.contains(card)) {
            boolean success = stone.addCard(card, this);
            if (success) {
                hand.remove(card);
                return true;
            }
        }
        return false;
    }

    /**
     * Tente de revendiquer une borne.
     * @param stone borne cible
     * @return true si la borne est remportée
     */
    public boolean claim(Stone stone) {
        if (stone != null) {
            return stone.claim(this);
        }
        return false;
    }

    /**
     * @param opponent adversaire
     * @return true si le joueur peut jouer une carte Tactique
     */
    public boolean canPlayTactic(Player opponent) {
        if (opponent == null) {
            return true;
        }
        return this.tacticsPlayedCount <= opponent.tacticsPlayedCount;
    }

    //return this.tacticsPlayedCount <= opponent.tacticsPlayedCount + 1; ???

    /** @return copie de la main du joueur */
    public List<Card> getHand() {
        return new ArrayList<>(hand);
    }

    /** @return identifiant du joueur */
    public int getRole() {
        return role;
    }

    /** @return score du joueur */
    public int getScore() {
        return score;
    }

    /** @return nombre de cartes Tactique jouées */
    public int getTacticsPlayedCount() {
        return tacticsPlayedCount;
    }

    public void playTurn(Game game) {}
}
