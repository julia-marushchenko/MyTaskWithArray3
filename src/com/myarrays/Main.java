/**
 *  Task: Given an array, generate a new array that is reverse of it.
 */

package com.myarrays;

import java.util.Arrays;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating an array filled with integers.
        int[] array = {4, 9, 8, 6, 4, 3, 2, 1, 11, 12, 14, 15, 16, 7, 6, 7, 8};

        // Creating an empty resulting array.
        int[] array_result = new int[array.length];

        // Counter.
        int counter = 0;

        // Iterating through the array and reversing it.
        for (int i = array.length - 1; i > -1; i--) {

            array_result[counter] = array[i];
            counter++;

        }

        // Printing array_result to console.
        System.out.println(Arrays.toString(array_result));

    }
}