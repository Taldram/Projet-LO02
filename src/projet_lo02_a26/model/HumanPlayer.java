package projet_lo02_a26.model;

import java.util.Scanner;
import java.util.List;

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

        //Displaying the current state of the stones
        System.out.println("Here is the current state of the stones.");
        for (int i = 0; i <= 8; i++) {
            System.out.println(stones.get(i).toString()) ;
        }

        //Displaying the hand with indices
        System.out.println("Here is your hand !");
        for  (int i=0; i <hand.size(); i++){
            System.out.println("[" + i + ": " + hand.get(i) + "]");
        }
        System.out.println();

        //Choosing the card and the stone
        boolean played = false;
        while (!played){
            System.out.println("Pick the card to play by indicating its index in your hand (0 - " + (hand.size()-1) + ") : ");
            int indexHand = SCANNER.nextInt();

            System.out.println("Choose the stone you want to play on (1-9) : ");
            int indexStone = SCANNER.nextInt()-1;

            if (indexHand < 0 || indexHand >= hand.size() || indexStone < 0 || indexStone >= stones.size()) {
                System.out.println("Invalid index. Try again.");
                continue;
            }

            Card chosencard = hand.get(indexHand);
            Stone chosenStone = stones.get(indexStone);

            played = this.playCard(chosencard, chosenStone);
            if (!played){
                System.out.println("Cannot play on Stone " + (indexStone + 1) + " since it is already claimed or full. Try again.");
            }
        }

        //Check if there are some claimable Stones
        for (Stone stone : stones){
            if (this.claim(stone)){
                System.out.println("Player " + this.getRole() + " claimed Stone " + stone.getId() + " !");
            }
        }

        //Draw a card
        if (!game.getClanDeck().isEmpty()){
            this.drawCard(game.getClanDeck());
        }
    }
}
