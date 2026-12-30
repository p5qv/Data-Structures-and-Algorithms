package assignment_2;

import java.util.Stack;

/**
 * Assignment 2 - Stack Questions (Q1 to Q2)
 */
public class StackQuestions {

    // ============================================================
    // Q1: Write a function to reverse a string using Stack.
    // Push every character, then pop them all: the last
    // character pushed is popped first, so the string reverses.
    // Example: "hello" -> "olleh"
    // Time complexity: O(n)  |  Space: O(n)
    // ============================================================
    public static String reverseStringUsingStack(String str) {
        if (str == null) {
            return null;
        }
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }
        return result.toString();
    }

    // ============================================================
    // Q2: Write a function to sort a stack using only
    // another Stack.
    // Pop elements from the original stack one by one and
    // insert each into the temporary stack in the right
    // place (smaller elements are moved back to the original
    // stack temporarily). At the end, the temporary stack
    // holds the elements so that popping it gives them in
    // ascending order (smallest on top).
    // No arrays, lists or built-in sort are used.
    // Time complexity: O(n^2)  |  Space: O(n)
    // ============================================================
    public static Stack<Integer> sortStack(Stack<Integer> stack) {
        Stack<Integer> tempStack = new Stack<>();

        while (!stack.isEmpty()) {
            int current = stack.pop();

            // Move smaller elements back to the original stack,
            // so the current element goes below larger ones.
            while (!tempStack.isEmpty() && tempStack.peek() < current) {
                stack.push(tempStack.pop());
            }
            tempStack.push(current);
        }

        // tempStack is the sorted stack (smallest on top).
        return tempStack;
    }
}
