package projet_lo02_a26.model;
import projet_lo02_a26.model.strategy.*;
import projet_lo02_a26.model.tactics.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.*;

/** Représente une partie de Schotten Totten (Singleton). */
public final class Game implements Serializable{

    private static Game instance;
    private static final Scanner SCANNER = new Scanner(System.in);
    private List<Card> discardPile = new ArrayList<>();
    private Card lastPlayedCard;

    private static final long serialVersionUID = 1L;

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

        boolean choice = false;
        int gamemode = 0;
        //Choix du type de jeu
        while (!choice) {
            System.out.println("Pick the gamemode : 1. Human vs Human  2. Human vs Computer ");
            gamemode = SCANNER.nextInt();

            if (gamemode != 1 && gamemode != 2 ) {
                System.out.println("Invalid gamemode. Try again.");
            } else  {
                choice = true;
            }
        }

        //Instanciation des joueurs
        Player player1 = new HumanPlayer(1);
        Player player2 = null;

        if (gamemode == 1) {
            player2 = new HumanPlayer(2);
        } else if (gamemode == 2) {
            int diff = 0;
            while (diff != 1 && diff != 2) {
                System.out.println("Pick Computer difficulty : 1. Random  2. Smart");
                diff = SCANNER.nextInt();
                if (diff != 1 && diff != 2) {
                    System.out.println("Invalid choice. Try again.");
                }
            }
            PlayStrategy strategy = (diff == 1) ? new RandomStrategy() : new SmartStrategy();
            player2 = new AIPlayer(2, strategy);
        }
        startGame(player1, player2);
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

        //Checks if player wants the extension
        boolean choice = false;
        int ext = 0;
        while (!choice) {
            System.out.println("Pick the rules : 1. Without the Tactic Extension  2. With the Tactic Extension ");
            ext = SCANNER.nextInt();

            if (ext != 1 && ext != 2 ) {
                System.out.println("Invalid input. Try again.");
            } else  {
                choice = true;
            }
        }

        if (ext == 1) {
            isExtension = false;
        } else {
            isExtension = true;
        }

        if (isExtension) {
            //Instanciation of all the cards
            List<Card> tacticCards = new ArrayList<>();

            // Elite Troops with 2 jokers as per the rules
            tacticCards.add(new Joker());
            tacticCards.add(new Joker());
            tacticCards.add(new Spy());
            tacticCards.add(new ShieldBearer());

            // Combat Modes
            tacticCards.add(new BlindMansBluff());
            tacticCards.add(new MudFight());

            // Ruses
            tacticCards.add(new Banshee());
            tacticCards.add(new Traiter());
            tacticCards.add(new Strategist());
            tacticCards.add(new Recruiter());

            // Custom Extension Cards
            tacticCards.add(new Mirror());
            tacticCards.add(new Scout());

            tacticDeck = new Deck(tacticCards);

            tacticDeck.shuffle();
            for (int i = 0; i < 7; i++) {
                player1.drawCard(clanDeck);
                player2.drawCard(clanDeck);
            }
        } else {
            // Distribue 6 cartes Clan à chaque joueur
            for (int i = 0; i < 6; i++) {
                player1.drawCard(clanDeck);
                player2.drawCard(clanDeck);
            }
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

    public Player checkWinner() {
        if (players.size() < 2 || stones.size() < 9) {
            return null;
        }

        Player player1 = players.get(0);
        Player player2 = players.get(1);

        int total1 = 0;
        int total2 = 0;
        int streak1 = 0;
        int streak2 = 0;

        for (int i = 0; i <= 8; i++) {
            Player owner = stones.get(i).getOwner();

            if (owner == null) {
                streak1 =0;
                streak2 =0;
            } else if (owner == player1) {
                total1++;
                streak1++;
                streak2 = 0;
                if (total1 >= 5 || streak1 >= 3) {
                    return player1;
                }
            } else if (owner == player2) {
                total2++;
                streak2++;
                streak1 = 0;
                if (total2 >= 5 || streak2 >= 3) {
                    return player2;
                }
            }
        }

        return null;
    }

    public boolean isGameOver() {
        return (checkWinner() != null);
    }

    public void nextTurn() {
        if (isGameOver()) {
            return;
        }
        Player thisPlayer = getCurrentPlayer();
        System.out.println("--- Turn " + (turnNumber + 1) + " | Player " + thisPlayer.getRole() + " ---");

        //Actual gameplay is handled by the playTurn function since it's different for humans and AI
        thisPlayer.playTurn(this);

        turnNumber++;

    }

    public void playGame() {
        while (!isGameOver()) {
            nextTurn();
        }

        Player winner = checkWinner();
        System.out.println("Game over ! Winner is Player " + winner.getRole());
    }

    public List<Card> getDiscardPile() {
        return discardPile;
    }

    public Card getLastPlayedCard() {
        return lastPlayedCard;
    }

    public void setLastPlayedCard(Card lastPlayedCard) {
        this.lastPlayedCard = lastPlayedCard;
    }

    /**
     * Saves the current game state to a binary file.
     * @param filePath path to the save file (e.g., "save.ser")
     */
    public void saveGame(String filePath) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(this);
            System.out.println("Game saved successfully to " + filePath);
        } catch (IOException e) {
            System.out.println("Failed to save game: " + e.getMessage());
        }
    }

    /**
     * Loads a saved game state from a binary file and updates the Singleton instance.
     * @param filePath path to the save file (e.g., "save.ser")
     * @return the loaded Game, or null if loading failed
     */
    public static Game loadGame(String filePath) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            Game loadedGame = (Game) ois.readObject();
            instance = loadedGame; // Keep the Singleton in sync!
            System.out.println("Game loaded successfully from " + filePath);
            return loadedGame;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Failed to load game: " + e.getMessage());
            return null;
        }
    }

}
