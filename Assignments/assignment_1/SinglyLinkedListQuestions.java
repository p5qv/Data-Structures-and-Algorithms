package assignment_1;

/**
 * Assignment 1 - Singly Linked List Questions (Q5 to Q9)
 * Node structure: data + next only (one direction).
 */
public class SinglyLinkedListQuestions {

    // Singly linked list node
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Helper: build a list from values, e.g. buildList(1, 2, 3) -> 1 -> 2 -> 3
    public static Node buildList(int... values) {
        Node head = null;
        Node tail = null;
        for (int value : values) {
            Node newNode = new Node(value);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }
        return head;
    }

    // Helper: convert list to string like "1 -> 2 -> 3 -> null"
    public static String listToString(Node head) {
        StringBuilder sb = new StringBuilder();
        for (Node curr = head; curr != null; curr = curr.next) {
            sb.append(curr.data).append(" -> ");
        }
        sb.append("null");
        return sb.toString();
    }

    // ============================================================
    // Q5: Write a function to concatenate two linked lists
    // Connects the tail of the first list to the head of the
    // second list, and returns the head of the result.
    // Time complexity: O(n)  |  Space: O(1)
    // ============================================================
    public static Node concatenate(Node list1, Node list2) {
        if (list1 == null) {
            return list2;
        }
        Node curr = list1;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = list2;
        return list1;
    }

    // ============================================================
    // Q6: Write a function to rotate a linked list to the
    // right by k places, where k is a non-negative integer.
    // Example: 1->2->3->4->5, k=2  =>  4->5->1->2->3
    // If k is larger than the length, k % length is used.
    // Time complexity: O(n)  |  Space: O(1)
    // ============================================================
    public static Node rotateRight(Node head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }
        // Find length and tail
        int length = 1;
        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }
        k = k % length;
        if (k == 0) {
            return head;
        }
        // The new tail is at position (length - k - 1), 0-based
        Node newTail = head;
        for (int i = 0; i < length - k - 1; i++) {
            newTail = newTail.next;
        }
        Node newHead = newTail.next;
        newTail.next = null;   // break the circle
        tail.next = head;      // old tail now points to old head
        return newHead;
    }

    // ============================================================
    // Q7: Write a function to search for an element in a
    // singly linked list and return its position.
    // Position is counting from 1 (first node = position 1).
    // Returns -1 if the element is not found.
    // Time complexity: O(n)  |  Space: O(1)
    // ============================================================
    public static int searchPosition(Node head, int value) {
        int position = 1;
        for (Node curr = head; curr != null; curr = curr.next, position++) {
            if (curr.data == value) {
                return position;
            }
        }
        return -1;
    }

    // ============================================================
    // Q8: Write a function to find the index of a given data
    // value in a linked list. If not found, return -1.
    // Index is counting from 0 (first node = index 0).
    // Note: Q7 returns a 1-based position, Q8 a 0-based index.
    // Time complexity: O(n)  |  Space: O(1)
    // ============================================================
    public static int findIndex(Node head, int value) {
        int index = 0;
        for (Node curr = head; curr != null; curr = curr.next, index++) {
            if (curr.data == value) {
                return index;
            }
        }
        return -1;
    }

    // ============================================================
    // Q9: Write a function to remove at a specific position
    // from a singly linked list.
    // Position is 1-based (position 1 removes the head).
    // If the position is out of range, the list is unchanged.
    // Time complexity: O(n)  |  Space: O(1)
    // ============================================================
    public static Node removeAtPosition(Node head, int position) {
        if (head == null || position < 1) {
            return head;
        }
        if (position == 1) {
            return head.next; // remove head
        }
        // Stop at the node BEFORE the one we want to remove
        Node curr = head;
        for (int i = 1; i < position - 1 && curr != null; i++) {
            curr = curr.next;
        }
        if (curr == null || curr.next == null) {
            System.out.println("Position " + position + " is out of range, nothing removed.");
            return head;
        }
        curr.next = curr.next.next; // skip (remove) the target node
        return head;
    }
}
