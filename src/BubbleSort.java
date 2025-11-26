/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hafiz
 */

import java.util.Arrays;
public class BubbleSort {
    public static void bubbleSort(int[] myArray) {
        int firstPos = 0;
        int lastPos = myArray.length - 1;
        int lastSwapPos, temp, numComparisons = 0, numSwaps = 0;
        
        while (firstPos < lastPos) {
            lastSwapPos = firstPos;
            
            for (int i = firstPos; i <= lastPos - 1; i++) {
                numComparisons++;
                if (myArray[i] > myArray[i + 1]) {
                    numSwaps++;
                    
                    temp = myArray[i + 1];
                    myArray[i + 1] = myArray[i];
                    myArray[i] = temp;
                    
                    lastSwapPos = i;
                }
            }
            lastPos = lastSwapPos;
        }
        System.out.printf("I made %d comparisons and %d swaps%n", numComparisons, numSwaps);
        
    }
    public static void main(String[] args) {
        
        int[] arr1 = { 5, 10, 9, 3, 54, 23, 1, 6, 32, 8};
        System.out.println("\n" + Arrays.toString(arr1));
        bubbleSort(arr1);
        System.out.println(Arrays.toString(arr1));
        
        int[] arr3 = { 54, 32, 23, 10, 9, 8, 6, 5, 3, 1 };
        System.out.println("\n" + Arrays.toString(arr3));
        bubbleSort(arr3);
        System.out.println(Arrays.toString(arr3));
    }
}
