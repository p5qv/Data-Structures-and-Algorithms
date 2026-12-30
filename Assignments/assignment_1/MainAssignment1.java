package assignment_1;

import java.util.Random;

/**
 * Assignment 1 - Main: tests every question (Q1 to Q16).
 * Run:  java -cp . assignment_1.MainAssignment1   (from the Assignments folder)
 */
public class MainAssignment1 {

    public static void main(String[] args) {

        // ---------- Q1: Clone an array ----------
        System.out.println("=== Q1: Clone an array ===");
        int[] arr1 = {10, 20, 30, 40, 50};
        int[] cloned = ArrayQuestions.cloneArray(arr1);
        cloned[0] = 99; // changing the clone...
        System.out.println("Original: " + ArrayQuestions.toString(arr1) + "  (unchanged)");
        System.out.println("Clone   : " + ArrayQuestions.toString(cloned));
        System.out.println();

        // ---------- Q2: Remove a random element ----------
        System.out.println("=== Q2: Remove a random element from an array ===");
        int[] arr2 = {10, 20, 30, 40, 50};
        // Seeded random (42) so the output is the same every run.
        int[] afterRandom = ArrayQuestions.removeRandomElement(arr2, new Random(42));
        System.out.println("Before: " + ArrayQuestions.toString(arr2));
        System.out.println("After : " + ArrayQuestions.toString(afterRandom));
        System.out.println();

        // ---------- Q3: Remove a specific element ----------
        System.out.println("=== Q3: Remove a specific element from an array ===");
        int[] arr3 = {10, 20, 30, 40, 50};
        System.out.println("Remove 30 from " + ArrayQuestions.toString(arr3)
                + " -> " + ArrayQuestions.toString(ArrayQuestions.removeSpecificElement(arr3, 30)));
        System.out.println("Remove 99 from " + ArrayQuestions.toString(arr3)
                + " -> " + ArrayQuestions.toString(ArrayQuestions.removeSpecificElement(arr3, 99)));
        System.out.println();

        // ---------- Q4: Reverse an array ----------
        System.out.println("=== Q4: Reverse an array ===");
        int[] arr4 = {1, 2, 3, 4, 5};
        System.out.println("Before: " + ArrayQuestions.toString(arr4));
        System.out.println("After : " + ArrayQuestions.toString(ArrayQuestions.reverseArray(arr4)));
        System.out.println();

        // ---------- Q5: Concatenate two linked lists ----------
        System.out.println("=== Q5: Concatenate two singly linked lists ===");
        var listA = SinglyLinkedListQuestions.buildList(1, 2, 3);
        var listB = SinglyLinkedListQuestions.buildList(4, 5, 6);
        var concatenated = SinglyLinkedListQuestions.concatenate(listA, listB);
        System.out.println("Result: " + SinglyLinkedListQuestions.listToString(concatenated));
        System.out.println();

        // ---------- Q6: Rotate right by k ----------
        System.out.println("=== Q6: Rotate a linked list to the right by k = 2 ===");
        var list6 = SinglyLinkedListQuestions.buildList(1, 2, 3, 4, 5);
        System.out.println("Before: " + SinglyLinkedListQuestions.listToString(list6));
        var rotated = SinglyLinkedListQuestions.rotateRight(list6, 2);
        System.out.println("After : " + SinglyLinkedListQuestions.listToString(rotated));
        System.out.println();

        // ---------- Q7: Search and return position (1-based) ----------
        System.out.println("=== Q7: Search in singly linked list, return position ===");
        var list7 = SinglyLinkedListQuestions.buildList(10, 20, 30, 40);
        System.out.println("Position of 30: " + SinglyLinkedListQuestions.searchPosition(list7, 30));
        System.out.println("Position of 99: " + SinglyLinkedListQuestions.searchPosition(list7, 99) + " (not found)");
        System.out.println();

        // ---------- Q8: Find index (0-based) ----------
        System.out.println("=== Q8: Find index in linked list (0-based, -1 if not found) ===");
        var list8 = SinglyLinkedListQuestions.buildList(10, 20, 30, 40);
        System.out.println("Index of 40: " + SinglyLinkedListQuestions.findIndex(list8, 40));
        System.out.println("Index of 99: " + SinglyLinkedListQuestions.findIndex(list8, 99) + " (not found)");
        System.out.println();

        // ---------- Q9: Remove at specific position ----------
        System.out.println("=== Q9: Remove at position 2 from singly linked list ===");
        var list9 = SinglyLinkedListQuestions.buildList(1, 2, 3, 4, 5);
        System.out.println("Before: " + SinglyLinkedListQuestions.listToString(list9));
        list9 = SinglyLinkedListQuestions.removeAtPosition(list9, 2);
        System.out.println("After removing position 2: " + SinglyLinkedListQuestions.listToString(list9));
        list9 = SinglyLinkedListQuestions.removeAtPosition(list9, 1);
        System.out.println("After removing position 1: " + SinglyLinkedListQuestions.listToString(list9));
        System.out.println();

        // ---------- Q10: Remove duplicates from doubly linked list ----------
        System.out.println("=== Q10: Remove duplicates from doubly linked list ===");
        var dll10 = DoublyLinkedListQuestions.buildList(1, 2, 2, 3, 1, 4, 4);
        System.out.println("Before: " + DoublyLinkedListQuestions.listToString(dll10));
        dll10 = DoublyLinkedListQuestions.removeDuplicates(dll10);
        System.out.println("After : " + DoublyLinkedListQuestions.listToString(dll10));
        System.out.println();

        // ---------- Q11: Traverse doubly linked list in reverse ----------
        System.out.println("=== Q11: Traverse doubly linked list in reverse ===");
        var dll11 = DoublyLinkedListQuestions.buildList(1, 2, 3, 4);
        System.out.println("Forward: " + DoublyLinkedListQuestions.listToString(dll11));
        DoublyLinkedListQuestions.traverseReverseAndPrint(dll11);
        System.out.println();

        // ---------- Q12: Search in doubly linked list ----------
        System.out.println("=== Q12: Search in doubly linked list ===");
        var dll12 = DoublyLinkedListQuestions.buildList(5, 10, 15, 20);
        int pos12 = DoublyLinkedListQuestions.search(dll12, 15);
        System.out.println("15 found at position: " + (pos12 == -1 ? "not found" : pos12));
        int pos12b = DoublyLinkedListQuestions.search(dll12, 99);
        System.out.println("99 found at position: " + (pos12b == -1 ? "not found (-1)" : pos12b));
        System.out.println();

        // ---------- Q13: Insert at position in circular list ----------
        System.out.println("=== Q13: Insert at position 2 in circular linked list ===");
        var cll13 = CircularLinkedListQuestions.buildList(1, 2, 3);
        System.out.println("Before            : " + CircularLinkedListQuestions.listToString(cll13));
        cll13 = CircularLinkedListQuestions.insertAtPosition(cll13, 99, 2);
        System.out.println("Insert 99 at pos 2: " + CircularLinkedListQuestions.listToString(cll13));
        cll13 = CircularLinkedListQuestions.insertAtPosition(cll13, 77, 1);
        System.out.println("Insert 77 at pos 1: " + CircularLinkedListQuestions.listToString(cll13));
        System.out.println();

        // ---------- Q14: Delete at position in circular list ----------
        System.out.println("=== Q14: Delete from position 2 in circular linked list ===");
        var cll14 = CircularLinkedListQuestions.buildList(1, 2, 3, 4);
        System.out.println("Before            : " + CircularLinkedListQuestions.listToString(cll14));
        cll14 = CircularLinkedListQuestions.deleteAtPosition(cll14, 2);
        System.out.println("Delete pos 2      : " + CircularLinkedListQuestions.listToString(cll14));
        cll14 = CircularLinkedListQuestions.deleteAtPosition(cll14, 1);
        System.out.println("Delete pos 1      : " + CircularLinkedListQuestions.listToString(cll14));
        System.out.println();

        // ---------- Q15: Search in circular list ----------
        System.out.println("=== Q15: Search in circular linked list ===");
        var cll15 = CircularLinkedListQuestions.buildList(10, 20, 30, 40);
        int pos15 = CircularLinkedListQuestions.search(cll15, 30);
        System.out.println("30 found at position: " + (pos15 == -1 ? "not found" : pos15));
        int pos15b = CircularLinkedListQuestions.search(cll15, 99);
        System.out.println("99 found at position: " + (pos15b == -1 ? "not found (-1)" : pos15b));
        System.out.println();

        // ---------- Q16: Split circular list into two halves ----------
        System.out.println("=== Q16: Split circular linked list into two halves ===");
        var cll16 = CircularLinkedListQuestions.buildList(1, 2, 3, 4, 5, 6);
        System.out.println("Before: " + CircularLinkedListQuestions.listToString(cll16));
        var halves = CircularLinkedListQuestions.splitIntoTwoHalves(cll16);
        System.out.println("First half : " + CircularLinkedListQuestions.listToString(halves[0]));
        System.out.println("Second half: " + CircularLinkedListQuestions.listToString(halves[1]));

        System.out.println();
        System.out.println("All Assignment 1 questions (Q1-Q16) ran successfully.");
    }
}
