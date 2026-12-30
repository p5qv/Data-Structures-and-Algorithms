package assignment_1;

/**
 * Assignment 1 - Doubly Linked List Questions (Q10 to Q12)
 * Node structure: prev + data + next (both directions).
 */
public class DoublyLinkedListQuestions {

    // Doubly linked list node
    static class DNode {
        int data;
        DNode prev;
        DNode next;

        DNode(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    // Helper: build a doubly linked list from values
    public static DNode buildList(int... values) {
        DNode head = null;
        DNode tail = null;
        for (int value : values) {
            DNode newNode = new DNode(value);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }
        return head;
    }

    // Helper: print forward, e.g. "1 <-> 2 <-> 3"
    public static String listToString(DNode head) {
        StringBuilder sb = new StringBuilder();
        for (DNode curr = head; curr != null; curr = curr.next) {
            sb.append(curr.data);
            if (curr.next != null) {
                sb.append(" <-> ");
            }
        }
        return sb.length() == 0 ? "empty" : sb.toString();
    }

    // ============================================================
    // Q10: Write a function to remove duplicate elements
    // from a doubly linked list.
    // Keeps the FIRST occurrence of each value and removes
    // every later duplicate. Works for any order of values
    // (not only sorted lists).
    // To remove a node: link its prev and next neighbours
    // together (both next and prev pointers must be fixed).
    // Time complexity: O(n^2)  |  Space: O(1)
    // ============================================================
    public static DNode removeDuplicates(DNode head) {
        if (head == null) {
            return head;
        }
        for (DNode curr = head; curr != null; curr = curr.next) {
            DNode dup = curr.next;
            while (dup != null) {
                DNode nextDup = dup.next; // save next before unlinking
                if (dup.data == curr.data) {
                    // Unlink dup node
                    if (dup.prev != null) {
                        dup.prev.next = dup.next;
                    }
                    if (dup.next != null) {
                        dup.next.prev = dup.prev;
                    }
                }
                dup = nextDup;
            }
        }
        return head;
    }

    // ============================================================
    // Q11: Write a function to traverse a doubly linked list
    // in reverse and print all the elements.
    // Go to the tail using next, then walk back using prev.
    // Time complexity: O(n)  |  Space: O(1)
    // ============================================================
    public static void traverseReverseAndPrint(DNode head) {
        if (head == null) {
            System.out.println("Reverse traversal: empty list");
            return;
        }
        DNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        System.out.print("Reverse traversal: ");
        for (DNode curr = tail; curr != null; curr = curr.prev) {
            System.out.print(curr.data);
            if (curr.prev != null) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }

    // ============================================================
    // Q12: Write a function to search for an element in a
    // doubly linked list.
    // Returns the 1-based position of the first occurrence,
    // or -1 if the element is not found.
    // Time complexity: O(n)  |  Space: O(1)
    // ============================================================
    public static int search(DNode head, int value) {
        int position = 1;
        for (DNode curr = head; curr != null; curr = curr.next, position++) {
            if (curr.data == value) {
                return position;
            }
        }
        return -1;
    }
}
