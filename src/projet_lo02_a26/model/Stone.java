package projet_lo02_a26.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Représente une borne. */
public class Stone {

    private int id;
    private int maxCardsPerSide = 3;
    private boolean blindManBluffActive = false;

    private Player owner = null;
    private Player firstCompleter = null;

    private Map<Player, List<Card>> cardsByPlayer = new HashMap<>();

    /**
     * @param id numéro de la borne
     */
    public Stone(int id) {
        this.id = id;
    }

    /**
     * Ajoute une carte côté joueur si la pose est autorisée.
     * @param card carte à poser
     * @param player joueur qui pose la carte
     * @return true si la carte a été posée
     */
    public boolean addCard(Card card, Player player) {
        if (card == null || player == null || owner != null) {
            return false;
        }

        List<Card> playerCards = cardsByPlayer.getOrDefault(player, new ArrayList<>());
        if (playerCards.size() >= maxCardsPerSide) {
            return false;
        }

        playerCards.add(card);
        cardsByPlayer.put(player, playerCards);

        if (playerCards.size() == maxCardsPerSide && firstCompleter == null) {
            firstCompleter = player;
        }

        return true;
    }

    /** @return numéro de la borne */
    public int getId() {
        return id;
    }

    /** @return propriétaire de la borne, ou null si non revendiquée */
    public Player getOwner() {
        return owner;
    }

    /** @return true si la borne est déjà revendiquée */
    public boolean isClaimed() {
        return owner != null;
    }

    /**
     * @param player joueur concerné
     * @return cartes posées par ce joueur sur la borne
     */
    public List<Card> getCards(Player player) {
        return cardsByPlayer.getOrDefault(player, new ArrayList<>());
    }

    /** @return nombre maximal de cartes par côté */
    public int getMaxCardsPerSide() {
        return maxCardsPerSide;
    }

    /** @return true si BlindMan est actif sur la borne */
    public boolean isBlindManBluffActive() {
        return blindManBluffActive;
    }

    /** @return premier joueur à avoir complété son côté, ou null */
    public Player getFirstCompleter() {
        return firstCompleter;
    }
}
