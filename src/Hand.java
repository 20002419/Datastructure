/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hafiz
 */



import java.util.Arrays;

public class Hand {

    private Card[] cards;

    public Hand() {
        cards = new Card[5];
        for (int i = 0; i < 5; i++) {
            cards[i] = new Card();   // uses your existing Card class
        }
        Arrays.sort(cards);
    }

    public boolean inHand(Card searchCard) {
        for (int i = 0; i < 5; i++) {
            if (cards[i].compareTo(searchCard) == 0)
                return true;
        }
        return false;
    }

    @Override
    public String toString() {
        String result = "";
        for (int i = 0; i < 5; i++) {
            result += cards[i].toString() + ", ";
        }
        return result;
    }

    public static void main(String[] args) {
        Hand hand = new Hand();
        System.out.println("Hand: " + hand);

        for (int i = 0; i < 10; i++) {
            Card randomCard = new Card();
            boolean found = hand.inHand(randomCard);

            String msg = found ?
                "Positive, the rank is contained in the hand." :
                "Negative, the card is not contained in the hand.";

            System.out.println("Random card = " + randomCard + ": " + msg);
        }
    }
}