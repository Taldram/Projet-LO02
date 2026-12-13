package projet_lo02_a26.model;

import java.util.ArrayList;
import java.util.List;

/** Représente une partie de Schotten Totten (Singleton). */
public final class Game {

    private static Game instance;

    private boolean isExtension;
    private int turnNumber;
    private List<Player> players;
    private List<Stone> stones;
    private Deck clanDeck;
    private Deck tacticDeck;

    private Game() {
        isExtension = false;
        turnNumber = 0;
        players = new ArrayList<>();
        stones = new ArrayList<>();
        clanDeck = new Deck();
        tacticDeck = new Deck(new ArrayList<>());
    }

    /** @return l'instance unique de Game */
    public static Game getInstance() {
        if (instance == null) {
            instance = new Game();
        }
        return instance;
    }

    /** Démarre une partie par défaut avec deux joueurs humains. */
    public void startGame() {
        startGame(new HumanPlayer(1), new HumanPlayer(2));
    }

    /**
     * Initialise une nouvelle partie avec les deux joueurs donnés.
     * @param player1 premier joueur
     * @param player2 second joueur
     */
    public void startGame(Player player1, Player player2) {
        if (player1 == null || player2 == null) {
            throw new IllegalArgumentException("Players cannot be null");
        }

        turnNumber = 0;
        stones = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            stones.add(new Stone(i));
        }

        players = new ArrayList<>();
        players.add(player1);
        players.add(player2);

        clanDeck = new Deck();
        clanDeck.shuffle();
        tacticDeck = new Deck(new ArrayList<>());

        // Distribue 6 cartes Clan à chaque joueur
        for (int i = 0; i < 6; i++) {
            player1.drawCard(clanDeck);
            player2.drawCard(clanDeck);
        }
    }

    /** @return liste des joueurs */
    public List<Player> getPlayers() {
        return players;
    }

    /** @return le joueur dont c'est le tour, ou null si la partie n'est pas lancée */
    public Player getCurrentPlayer() {
        if (players.size() < 2) {
            return null;
        }
        return players.get(turnNumber % 2);
    }

    /** @return l'adversaire du joueur courant, ou null si la partie n'est pas lancée */
    public Player getOpponent() {
        if (players.size() < 2) {
            return null;
        }
        return players.get((turnNumber + 1) % 2);
    }

    /** @return liste des 9 bornes */
    public List<Stone> getStones() {
        return stones;
    }

    /** @return pioche des cartes Clan */
    public Deck getClanDeck() {
        return clanDeck;
    }

    /** @return pioche des cartes Tactique */
    public Deck getTacticDeck() {
        return tacticDeck;
    }

    /** @return numéro du tour courant */
    public int getTurnNumber() {
        return turnNumber;
    }

    /** @return true si les extensions sont activées */
    public boolean isExtension() {
        return isExtension;
    }

    /** @param extension active ou désactive les extensions */
    public void setExtension(boolean extension) {
        isExtension = extension;
    }
}
