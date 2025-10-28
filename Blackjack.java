import java.util.*;

public class Blackjack {

    public static void main(String[] args) {
        Scanner player_input = new Scanner(System.in);
        Deck deck = new Deck();
        deck.shuffle();

        Hand player = new Hand();
        Hand dealer = new Hand();

        for (int i = 0; i < 2; i++) {
            player.addCard(deck.drawCard());
        }



        while (true) {
            System.out.println("Your hand: " + player + " (value: " + player.getValue() + ")");

            if (player.getValue() == 21) {
                break;
            }

            System.out.print("Hit or stand? ");
            String choice = player_input.nextLine();

            if (choice.equals("hit")) {
                player.addCard(deck.drawCard());
                if (player.getValue() > 21) {
                    System.out.println("Your hand: " + player + " (value: " + player.getValue() + ")");
                    System.out.println("You busted! Dealer wins.");
                    return;
                }
            } else if (choice.equals("stand")) {
                break;
            } else {
                System.out.println("Ok???");
            }
        }

        for (int i = 0; i < 2; i++) {
            dealer.addCard(deck.drawCard());
        }

        System.out.println("\nDealer's hand: " + dealer + " (value: " + dealer.getValue() + ")");
        while (dealer.getValue() < 18) {
            dealer.addCard(deck.drawCard());
            System.out.println("Dealer draws a card: " + dealer.getCards().get(dealer.getCards().size() - 1));
        }


        System.out.println("Dealer's final hand: " + dealer + " (value: " + dealer.getValue() + ")");
        int playerValue = player.getValue();
        int dealerValue = dealer.getValue();

        if (dealerValue > 21 || playerValue > dealerValue) {
            System.out.println("You win!");
        } 
        else if (playerValue < dealerValue) {
            System.out.println("You lose!");
        } 
        else {
            System.out.println("It's a tie!");
        }

        player_input.close();
    }
}