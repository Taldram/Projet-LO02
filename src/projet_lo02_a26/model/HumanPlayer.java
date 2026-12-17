package projet_lo02_a26.model;

import projet_lo02_a26.model.tactics.Ruses;

import java.util.Scanner;
import java.util.List;
import java.util.Arrays;

/** Représente un joueur humain. */
public class HumanPlayer extends Player {

    /**
     * @param role identifiant du joueur
     */
    public HumanPlayer(int role) {
        super(role);
    }

    private static final Scanner SCANNER = new Scanner(System.in);

    @Override
    public void playTurn(Game game) {
        List<Card> hand = this.getHand();
        List<Stone> stones = game.getStones();

        //Prints the states of the stones
        System.out.println("Here is the current state of the stones.");
        for (int i = 0; i <= 8; i++) {
            System.out.println(stones.get(i).toString());
        }

        //Prints the hand of the player
        System.out.println("Here is your hand !");
        for (int i = 0; i < hand.size(); i++) {
            System.out.println("[" + i + ": " + hand.get(i) + "]");
        }
        System.out.println();

        //Choice of card and stone
        boolean played = false;
        while (!played) {
            System.out.println("Pick the card to play by indicating its index in your hand (0 - " + (hand.size() - 1) + ") : ");
            int indexHand = SCANNER.nextInt();

            if (indexHand == -1) {
                game.saveGame("save.ser");
                System.exit(0);
            }

            if (indexHand < 0 || indexHand >= hand.size()) {
                System.out.println("Invalid index. Try again.");
                continue;
            }

            Card chosencard = hand.get(indexHand);
            Stone chosenStone = null;

            if (!(chosencard instanceof Ruses)) {
                System.out.println("Choose the stone you want to play on (1-9) : ");
                int indexStone = SCANNER.nextInt() - 1;
                if (indexStone < 0 || indexStone >= stones.size()) {
                    System.out.println("Invalid index. Try again.");
                    continue;
                }
                chosenStone = stones.get(indexStone);
            }

            played = this.playCard(chosencard, chosenStone, game);
            if (!played) {
                if (chosencard instanceof SpecialCard && !this.canPlayTactic(game.getOpponent())) {
                    System.out.println("Cannot play a Tactic card right now: you already played more tactics than your opponent.");
                } else {
                    System.out.println("Cannot play on this stone since it is already claimed or full. Try again.");
                }
            } else {
                game.setLastPlayedCard(chosencard);
            }
        }

        //Check if there are claimable stones
        for (Stone stone : stones) {
            if (this.claim(stone)) {
                System.out.println("Player " + this.getRole() + " claimed Stone " + stone.getId() + " !");
            }
        }

        //Draw a card
        if (game.isExtension()) {
            Deck deckToDraw = this.chooseDeckToDraw(game);
            if (deckToDraw != null && !deckToDraw.isEmpty()) {
                this.drawCard(deckToDraw);
            }
        } else {
            if (!game.getClanDeck().isEmpty()) {
                this.drawCard(game.getClanDeck());
            }
        }
    }


    @Override
    public Color chooseColor() {
        while (true) {
            System.out.println("Choose the color of your Tactic card : GREEN, BLUE, RED, YELLOW, PURPLE, TAN ");
            String chosenColor = SCANNER.next().trim().toUpperCase();
            try {
                return Color.valueOf(chosenColor);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid color. Please try again.");
            }
        }
    }

    @Override
    public int chooseValue(int[] allowedValues) {
        while (true) {
            System.out.println("Choose the value of your Tactic card, here are you choices : " +  Arrays.toString(allowedValues));
            int chosenValue = SCANNER.nextInt();

            for (int allowed : allowedValues) {
                if (chosenValue == allowed) {
                    return chosenValue;
                }
            }
            System.out.println("Invalid value. Try again.");
        }
    }

    @Override
    public Stone chooseStoneFromList(List<Stone> validStones) {
        while (true) {
            System.out.println("Choose the stone to play on, here are you choices : " +  validStones);
            int chosenStone = SCANNER.nextInt();

            for (Stone valid : validStones) {
                if (chosenStone == valid.getId()) {
                    return valid;
                }
            }
            System.out.println("Invalid value. Try again.");
        }
    }

    @Override
    public Card chooseCardFromList(List<Card> validCards) {
        while (true) {
            System.out.println("Pick the card to use your Tactic card on by indicating its index (0 - " + (validCards.size()-1) + ") : ");
            for (int i = 0; i < validCards.size(); i++) {
                System.out.println("[" + i + ": " + validCards.get(i) + "]");
            }

            int indexChosenCard = SCANNER.nextInt();

            if (indexChosenCard < 0 || indexChosenCard >= validCards.size()) {
                System.out.println("Invalid index. Try again.");
                continue;
            }

            Card chosenCard = validCards.get(indexChosenCard);
            return chosenCard;
        }
    }

    @Override
    public boolean chooseKeepOrDiscard() {
        while (true) {
            System.out.println("1. Keep the card and move it to another stone.  2. Discard it.");
            int choice = SCANNER.nextInt();

            if  (choice < 1 || choice > 2) {
                System.out.println("Invalid choice. Try again.");
            }

            if  (choice == 1) {
                return true;
            } else if (choice == 2) {
                return false;
            }
        }
    }

    @Override
    public Deck chooseDeckToDraw(Game game) {
        boolean clanEmpty = game.getClanDeck().isEmpty();
        boolean tacticEmpty = game.getTacticDeck().isEmpty();

        if (clanEmpty && tacticEmpty) {
            return null;
        }
        if (clanEmpty) {
            System.out.println("Clan deck is empty. Drawing from Tactic deck.");
            return game.getTacticDeck();
        }
        if (tacticEmpty) {
            System.out.println("Tactic deck is empty. Drawing from Clan deck.");
            return game.getClanDeck();
        }

        while (true) {
            System.out.println("Choose a deck to draw from: 1. Clan Deck  2. Tactic Deck");
            int choice = SCANNER.nextInt();
            if (choice == 1) {
                return game.getClanDeck();
            } else if (choice == 2) {
                return game.getTacticDeck();
            }
            System.out.println("Invalid choice. Try again.");
        }
    }

}
