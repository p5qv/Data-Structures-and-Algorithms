package assignment_1;

import java.util.Arrays;
import java.util.Random;

/**
 * Assignment 1 - Array Questions (Q1 to Q4)
 */
public class ArrayQuestions {

    // ============================================================
    // Q1: Write a program to clone an array
    // Returns a copy of the array. For primitive types (int),
    // clone() makes a real deep copy: changing the clone does
    // NOT change the original array.
    // Time complexity: O(n)  |  Space: O(n)
    // ============================================================
    public static int[] cloneArray(int[] arr) {
        if (arr == null) {
            return null;
        }
        return arr.clone();
    }

    // ============================================================
    // Q2: Write a program in Java to remove a random element
    // from an array.
    // Picks a random index, then builds a new array without
    // the element at that index (arrays have a fixed size,
    // so removal means creating a smaller array).
    // Time complexity: O(n)  |  Space: O(n)
    // ============================================================
    public static int[] removeRandomElement(int[] arr) {
        return removeRandomElement(arr, new Random());
    }

    public static int[] removeRandomElement(int[] arr, Random random) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }
        int index = random.nextInt(arr.length);
        System.out.println("Removing random element at index " + index + ": " + arr[index]);
        return removeAtIndex(arr, index);
    }

    // ============================================================
    // Q3: Write a program in Java to remove a specific element
    // from an array.
    // Removes the FIRST occurrence of the value. If the value
    // is not found, a copy of the array is returned unchanged.
    // Time complexity: O(n)  |  Space: O(n)
    // ============================================================
    public static int[] removeSpecificElement(int[] arr, int value) {
        if (arr == null) {
            return null;
        }
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println(value + " was not found in the array, nothing removed.");
            return arr.clone();
        }
        return removeAtIndex(arr, index);
    }

    // Helper method used by Q2 and Q3: new array without index.
    private static int[] removeAtIndex(int[] arr, int index) {
        int[] result = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != index) {
                result[j++] = arr[i];
            }
        }
        return result;
    }

    // ============================================================
    // Q4: Write a Java program to reverse an array
    // Two pointers: swap first with last, move inward.
    // Works in-place (same array is reversed and returned).
    // Time complexity: O(n)  |  Space: O(1)
    // ============================================================
    public static int[] reverseArray(int[] arr) {
        if (arr == null) {
            return null;
        }
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        return arr;
    }

    // Helper: print an array in a readable way.
    public static String toString(int[] arr) {
        return arr == null ? "null" : Arrays.toString(arr);
    }
}
