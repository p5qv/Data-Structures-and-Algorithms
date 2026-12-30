package assignment_2;

import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;

/**
 * Assignment 2 - Queue Questions (Q3 to Q5)
 */
public class QueueQuestions {

    // ============================================================
    // Q3: Write a function to reverse the order of elements
    // in a queue.
    // Dequeue everything into a stack, then enqueue it back:
    // the stack reverses the order (last in, first out).
    // Example: 1 2 3 4 5  ->  5 4 3 2 1
    // Time complexity: O(n)  |  Space: O(n)
    // ============================================================
    public static Queue<Integer> reverseQueue(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<>();

        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }
        while (!stack.isEmpty()) {
            queue.offer(stack.pop());
        }
        return queue;
    }

    // ============================================================
    // Q4: Implement a priority queue where the smallest
    // element is dequeued first.
    // Implemented with a min-heap (java.util.PriorityQueue
    // in its natural ordering keeps the smallest at the front).
    // enqueue/dequeue take O(log n) time. Unlike a normal
    // queue (FIFO), elements leave by priority, not arrival.
    // ============================================================
    public static class MinPriorityQueue {
        private final PriorityQueue<Integer> heap = new PriorityQueue<>();

        // Insert a value with its priority (smaller = higher priority)
        public void enqueue(int value) {
            heap.offer(value);
        }

        // Remove and return the smallest element
        public int dequeue() {
            if (heap.isEmpty()) {
                throw new NoSuchElementException("Priority queue is empty");
            }
            return heap.poll();
        }

        // Look at the smallest element without removing it
        public int peek() {
            if (heap.isEmpty()) {
                throw new NoSuchElementException("Priority queue is empty");
            }
            return heap.peek();
        }

        public boolean isEmpty() {
            return heap.isEmpty();
        }

        public int size() {
            return heap.size();
        }
    }

    // ============================================================
    // Q5: Write a function to merge two sorted queues into
    // a single sorted queue.
    // Assumption: both queues are sorted in ascending order
    // (smallest at the front). Repeatedly take the smaller
    // front element into the result, like merging two sorted
    // arrays. The two input queues are emptied by this.
    // Time complexity: O(n + m)  |  Space: O(n + m)
    // ============================================================
    public static Queue<Integer> mergeTwoSortedQueues(Queue<Integer> q1, Queue<Integer> q2) {
        Queue<Integer> result = new LinkedList<>();

        while (!q1.isEmpty() && !q2.isEmpty()) {
            if (q1.peek() <= q2.peek()) {
                result.offer(q1.poll());
            } else {
                result.offer(q2.poll());
            }
        }
        // Append whatever remains in either queue
        while (!q1.isEmpty()) {
            result.offer(q1.poll());
        }
        while (!q2.isEmpty()) {
            result.offer(q2.poll());
        }
        return result;
    }
}
