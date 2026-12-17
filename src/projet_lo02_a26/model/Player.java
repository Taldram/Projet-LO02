package projet_lo02_a26.model;
import projet_lo02_a26.model.tactics.*;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

/** Représente un joueur (humain ou IA). */
public abstract class Player implements Serializable{

    private int role;
    private int score;
    private int tacticsPlayedCount;
    private List<Card> hand;

    private static final long serialVersionUID = 1L;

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
    public boolean playCard(Card card, Stone stone, Game game) {
        if (card == null || !hand.contains(card)) {
            return false;
        }

        Player opponent = game.getOpponent();

        //Handle SpecialCard (Tactic cards)
        if (card instanceof SpecialCard specialCard) {
            if (!canPlayTactic(opponent)) {
                return false;
            }

            // Ruses don't go on a stone—they resolve immediately and discard themselves
            if (specialCard instanceof Ruses ruse) {
                hand.remove(card);
                ruse.applyEffect(game, this);
                tacticsPlayedCount++;
                return true;
            }

            // EliteTroops & CombatModes must be placed on a valid stone
            if (stone == null || !stone.addCard(card, this)) {
                return false;
            }

            hand.remove(card);
            if (specialCard instanceof CombatModes combat) {
                combat.setTargetStone(stone);
            }
            specialCard.applyEffect(game, this);
            tacticsPlayedCount++;
            return true;
        }

        //Handle normal ClanCard
        if (stone != null && stone.addCard(card, this)) {
            hand.remove(card);
            return true;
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

    //Exposes the situation and lets the player play cards, claim stones and draw
    public void playTurn(Game game) {}

    //Tactic Cards methods

    //Lets the player choose a color for their EliteTroops card
    public abstract Color chooseColor();

    //Lets the player choose a value for their EliteTroops card
    public abstract int chooseValue (int[] allowedValues);

    //Lets the player choose a stone for their Ruses card
    public abstract Stone chooseStoneFromList(List<Stone> validStones);

    //Lets the player choose a card from their opponents cards (placed on a stone)
    public abstract Card chooseCardFromList(List<Card> validCards);

    //Lets the player choose between discarding and moving a card for the Strategist Tactic Card
    public abstract boolean chooseKeepOrDiscard();

    //Lets the player choose decks for the Recruiter Tactic Card
    public abstract Deck chooseDeckToDraw(Game game);

}
