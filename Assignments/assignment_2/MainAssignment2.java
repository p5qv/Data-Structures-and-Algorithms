package assignment_2;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * Assignment 2 - Main: tests every question (Q1 to Q5).
 * Run:  java -cp . assignment_2.MainAssignment2   (from the Assignments folder)
 */
public class MainAssignment2 {

    public static void main(String[] args) {

        // ---------- Q1: Reverse a string using a stack ----------
        System.out.println("=== Q1: Reverse a string using Stack ===");
        String word = "hello";
        System.out.println("\"" + word + "\" reversed -> \""
                + StackQuestions.reverseStringUsingStack(word) + "\"");
        String word2 = "Data Structure";
        System.out.println("\"" + word2 + "\" reversed -> \""
                + StackQuestions.reverseStringUsingStack(word2) + "\"");
        System.out.println();

        // ---------- Q2: Sort a stack using another stack ----------
        System.out.println("=== Q2: Sort a stack using only another Stack ===");
        Stack<Integer> stack = new Stack<>();
        stack.push(3);
        stack.push(1);
        stack.push(4);
        stack.push(2);
        System.out.println("Stack before sorting: " + stack);
        Stack<Integer> sorted = StackQuestions.sortStack(stack);
        System.out.print("Popping the sorted stack: ");
        while (!sorted.isEmpty()) {
            System.out.print(sorted.pop() + " ");
        }
        System.out.println("(ascending order)");
        System.out.println();

        // ---------- Q3: Reverse the order of a queue ----------
        System.out.println("=== Q3: Reverse the order of elements in a queue ===");
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        queue.offer(4);
        queue.offer(5);
        System.out.println("Queue before: " + queue);
        QueueQuestions.reverseQueue(queue);
        System.out.println("Queue after : " + queue);
        System.out.println();

        // ---------- Q4: Priority queue (smallest first) ----------
        System.out.println("=== Q4: Priority queue (smallest element dequeued first) ===");
        QueueQuestions.MinPriorityQueue pq = new QueueQuestions.MinPriorityQueue();
        pq.enqueue(5);
        pq.enqueue(2);
        pq.enqueue(8);
        pq.enqueue(1);
        System.out.println("Enqueued: 5, 2, 8, 1");
        System.out.println("Peek (smallest): " + pq.peek());
        System.out.print("Dequeue order: ");
        while (!pq.isEmpty()) {
            System.out.print(pq.dequeue() + " ");
        }
        System.out.println();
        System.out.println();

        // ---------- Q5: Merge two sorted queues ----------
        System.out.println("=== Q5: Merge two sorted queues into one sorted queue ===");
        Queue<Integer> q1 = new LinkedList<>();
        q1.offer(1);
        q1.offer(3);
        q1.offer(5);
        q1.offer(7);
        Queue<Integer> q2 = new LinkedList<>();
        q2.offer(2);
        q2.offer(4);
        q2.offer(6);
        System.out.println("Queue 1 (sorted): " + q1);
        System.out.println("Queue 2 (sorted): " + q2);
        Queue<Integer> merged = QueueQuestions.mergeTwoSortedQueues(q1, q2);
        System.out.println("Merged (sorted): " + merged);
        System.out.println();

        System.out.println("All Assignment 2 questions (Q1-Q5) ran successfully.");
    }
}
