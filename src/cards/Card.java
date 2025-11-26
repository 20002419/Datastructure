/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hafiz
 */
import java.util.Random;

// Card class implements Comparable
public class Card implements Comparable<Card> {

    // Instance variables: store the numeric rank and suit
    private int rank;   // 0–12
    private int suit;   // 0–3

    private static Random random = new Random();

    // Static arrays mapping to readable names
    private static Integer[] rankValues = {2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14};
    private static String[] rankNames = {"2", "3", "4", "5", "6", "7", "8", "9",
            "10", "Jack", "Queen", "King", "Ace"};
    private static String[] suitNames = {"clubs", "diamonds", "hearts", "spades"};

    // DEFAULT constructor: random rank + random suit
    public Card() {
        this.rank = random.nextInt(13);  // 0–12
        this.suit = random.nextInt(4);   // 0–3
    }

    // SPECIFIC constructor
    public Card(int rank, int suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public int getRankValue() {
        return rankValues[rank];
    }

    public String getRankName() {
        return rankNames[rank];
    }

    public String getSuitName() {
        return suitNames[suit];
    }

    // compareTo method
    @Override
    public int compareTo(Card otherCard) {
        if (this.getRankValue() > otherCard.getRankValue()) {
            return 1;
        } else if (this.getRankValue() < otherCard.getRankValue()) {
            return -1;
        } else {
            return 0;
        }
    }

    @Override
    public String toString() {
        return getRankName() + " of " + getSuitName();
    }
}
