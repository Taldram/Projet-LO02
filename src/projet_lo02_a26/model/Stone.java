package projet_lo02_a26.model;

import projet_lo02_a26.model.tactics.EliteTroops;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.io.Serializable;

/** Représente une borne. */
public class Stone implements Serializable{

    private int id;
    private int maxCardsPerSide = 3;
    private boolean blindManBluffActive = false;

    private static final long serialVersionUID = 1L;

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

    private int getCardValue(Card card) {
        if (card instanceof ClanCard clanCard) {
            return clanCard.getValue();
        } else if (card instanceof EliteTroops eliteCard) {
            return eliteCard.getChosenValue();
        }
        return 0;
    }

    private Color getCardColor(Card card) {
        if (card instanceof ClanCard clanCard) {
            return clanCard.getColor();
        } else if (card instanceof EliteTroops eliteCard) {
            return eliteCard.getChosenColor();
        }
        return null;
    }


    /**
     * Évalue la combinaison d'une liste de cartes.
     * @param cards cartes posées d'un côté de la borne
     * @return la combinaison correspondante
     */
    public Combination evaluateCombination(List<Card> cards) {
        if (blindManBluffActive || cards == null || cards.isEmpty()) {
            return Combination.SUM;
        }

        List<Integer> values = new ArrayList<>();
        Color firstColor = getCardColor(cards.get(0));
        int firstValue = getCardValue(cards.get(0));

        boolean sameColor = true;
        boolean sameValue = true;

        for (Card card : cards) {
            int val = getCardValue(card);
            Color col = getCardColor(card);
            values.add(val);

            if (col == null || col != firstColor) {
                sameColor = false;
            }
            if (val != firstValue) {
                sameValue = false;
            }
        }

        Collections.sort(values);
        boolean isRun = true;
        for (int i = 0; i < values.size() - 1; i++) {
            if (values.get(i + 1) != values.get(i) + 1) {
                isRun = false;
                break;
            }
        }

        if (sameColor && isRun) {
            return Combination.COLOR_RUN;
        }
        if (sameValue) {
            return Combination.THREE_OF_A_KIND;
        }
        if (sameColor) {
            return Combination.COLOR;
        }
        if (isRun) {
            return Combination.RUN;
        }
        return Combination.SUM;
    }

    public int calculateSum(List<Card> cards) {
        int sum = 0;
        if (cards == null) {
            return 0;
        }
        for (Card card : cards) {
            sum += getCardValue(card);
        }
        return sum;
    }


    /**
     * Vérifie si un joueur peut revendiquer la borne.
     * @param player joueur qui tente la revendication
     * @return true si le joueur gagne la borne
     */
    public boolean isClaimableBy(Player player) {
        if (player == null || owner != null) {
            return false;
        }

        List<Card> playerCards = cardsByPlayer.getOrDefault(player, new ArrayList<>());
        if (playerCards.size() < maxCardsPerSide) {
            return false;
        }

        Player otherPlayer = null;
        for (Player p : cardsByPlayer.keySet()) {
            if (!p.equals(player)) {
                otherPlayer = p;
                break;
            }
        }

        if (otherPlayer == null) {
            return false;
        }

        List<Card> otherPlayerCards = cardsByPlayer.getOrDefault(otherPlayer, new ArrayList<>());
        if (otherPlayerCards.size() < maxCardsPerSide) {
            return false;
        }

        //Je crois qu'il y a une histoire comme quoi le joueur qui n'a posé que 2 cartes
        //a le droit d'en poser une 3e si sa combinaison actuelle est suceptible d'être gagnante

        Combination playerCombo = evaluateCombination(playerCards);
        Combination otherCombo = evaluateCombination(otherPlayerCards);

        if (playerCombo.ordinal() != otherCombo.ordinal()) {
            return playerCombo.ordinal() > otherCombo.ordinal();
        }

        int playerSum = calculateSum(playerCards);
        int otherSum = calculateSum(otherPlayerCards);
        //si égalité de combinaison
        if (playerSum != otherSum) {
            return playerSum > otherSum;
        }
        //si égalité parfaite
        return player.equals(firstCompleter);
    }

    /**
     * Revendique la borne pour un joueur si c'est autorisé.
     * @param player joueur qui revendique
     * @return true si la borne est remportée
     */
    public boolean claim(Player player) {
        if (isClaimableBy(player)) {
            owner = player;
            return true;
        }
        return false;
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

    public boolean isBlindManBluffActive() {
        return blindManBluffActive;
    }

    public void setBlindManBluffActive(boolean blindManBluffActive) {
        this.blindManBluffActive = blindManBluffActive;
    }


    /** @return premier joueur à avoir complété son côté, ou null */
    public Player getFirstCompleter() {
        return firstCompleter;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Stone ").append(id);
        sb.append(" [Owner: ").append(owner != null ? "Player " + owner.getRole() : "None").append("] -> ");

        for (Map.Entry<Player, List<Card>> entry : cardsByPlayer.entrySet()) {
            sb.append("Player ").append(entry.getKey().getRole())
                    .append(": ").append(entry.getValue()).append(" | ");
        }
        return sb.toString();
    }

    public void setMaxCardsPerSide(int maxCardsPerSide) {
        this.maxCardsPerSide = maxCardsPerSide;
    }

    public boolean removeCard(Player player, Card card) {
        if (player == null || card == null || this.isClaimed()) {
            return false;
        }

        List<Card> playerCards = cardsByPlayer.get(player);
        if (playerCards == null) {
            return false;
        }

        boolean removed = playerCards.remove(card);
        if (removed && playerCards.isEmpty()) {
            cardsByPlayer.remove(player);
        }
        return removed;
    }



}
