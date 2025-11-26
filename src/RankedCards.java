/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hafiz
 */



import java.util.Random;

public class RankedCards {
    public static void main(String[] args) {
        Card myCards[] = new Card[5];
        int biggestValue = -1, biggestPos = -1;
        
        Card temCard;
        for (int i = 0; i < 5; i++) {
            myCards[i] = new Card();
            
            if (myCards[i].getRankValue() > biggestValue) {
                biggestValue = myCards[i].getRankValue();
                biggestPos = i;
            }
        }
        System.out.println("My cards are...");
        for (Card card : myCards) {
            System.out.println(card);
        }
        System.out.println("\nThe biggest rank value is at position" + biggestPos);
        temCard = myCards[4];
        myCards[4] = myCards[biggestPos];
        myCards[biggestPos] = temCard;
        
        System.out.println("\nAfter swapping...");
        for (Card card : myCards) {
            System.out.println(card);
        }
    }
    
}