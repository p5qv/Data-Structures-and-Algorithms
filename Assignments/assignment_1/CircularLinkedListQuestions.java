package assignment_1;

/**
 * Assignment 1 - Circular Linked List Questions (Q13 to Q16)
 * Node structure: data + next. The last node's next points
 * back to the head (no null at the end). Empty list = null.
 * Positions are 1-based (position 1 = head).
 */
public class CircularLinkedListQuestions {

    // Circular linked list node
    static class CNode {
        int data;
        CNode next;

        CNode(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Helper: build a circular list from values
    public static CNode buildList(int... values) {
        CNode head = null;
        CNode tail = null;
        for (int value : values) {
            CNode newNode = new CNode(value);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }
        if (tail != null) {
            tail.next = head; // close the circle
        }
        return head;
    }

    // Helper: number of nodes (stop when back at head)
    public static int size(CNode head) {
        if (head == null) {
            return 0;
        }
        int count = 0;
        CNode curr = head;
        do {
            count++;
            curr = curr.next;
        } while (curr != head);
        return count;
    }

    // Helper: print once around the circle, e.g. "1 -> 2 -> 3 -> (back to 1)"
    public static String listToString(CNode head) {
        if (head == null) {
            return "empty";
        }
        StringBuilder sb = new StringBuilder();
        CNode curr = head;
        do {
            sb.append(curr.data).append(" -> ");
            curr = curr.next;
        } while (curr != head);
        sb.append("(back to ").append(head.data).append(")");
        return sb.toString();
    }

    // ============================================================
    // Q13: Write a function to insert a node at a specific
    // position in a circular linked list.
    // Position 1 inserts at the head, position (size + 1)
    // appends at the end. Returns the (possibly new) head.
    // Time complexity: O(n)  |  Space: O(1)
    // ============================================================
    public static CNode insertAtPosition(CNode head, int data, int position) {
        CNode newNode = new CNode(data);

        if (head == null) { // empty list: node points to itself
            newNode.next = newNode;
            return newNode;
        }
        if (position < 1 || position > size(head) + 1) {
            System.out.println("Invalid position " + position + ", nothing inserted.");
            return head;
        }
        if (position == 1) { // insert before head: find tail first
            CNode tail = head;
            while (tail.next != head) {
                tail = tail.next;
            }
            newNode.next = head;
            tail.next = newNode;
            return newNode; // new node becomes the head
        }
        // Move to the node BEFORE the insertion position
        CNode curr = head;
        for (int i = 1; i < position - 1; i++) {
            curr = curr.next;
        }
        newNode.next = curr.next;
        curr.next = newNode;
        return head;
    }

    // ============================================================
    // Q14: Write a function to delete a node from a specific
    // position in a circular linked list.
    // Position 1 deletes the head. Returns the new head
    // (null if the list becomes empty).
    // Time complexity: O(n)  |  Space: O(1)
    // ============================================================
    public static CNode deleteAtPosition(CNode head, int position) {
        if (head == null) {
            System.out.println("List is empty, nothing to delete.");
            return null;
        }
        if (position < 1 || position > size(head)) {
            System.out.println("Invalid position " + position + ", nothing deleted.");
            return head;
        }
        if (size(head) == 1) {
            return null; // deleting the only node empties the list
        }
        if (position == 1) { // delete head: tail must point to new head
            CNode tail = head;
            while (tail.next != head) {
                tail = tail.next;
            }
            tail.next = head.next;
            return head.next;
        }
        // Move to the node BEFORE the node to delete
        CNode curr = head;
        for (int i = 1; i < position - 1; i++) {
            curr = curr.next;
        }
        curr.next = curr.next.next; // skip (remove) the target node
        return head;
    }

    // ============================================================
    // Q15: Write a function to search for an element in a
    // circular linked list.
    // Returns the 1-based position, or -1 if not found.
    // Important: stop when we come back to head (do-while),
    // otherwise the search would loop forever.
    // Time complexity: O(n)  |  Space: O(1)
    // ============================================================
    public static int search(CNode head, int value) {
        if (head == null) {
            return -1;
        }
        CNode curr = head;
        int position = 1;
        do {
            if (curr.data == value) {
                return position;
            }
            curr = curr.next;
            position++;
        } while (curr != head);
        return -1;
    }

    // ============================================================
    // Q16: Write a function to split a circular linked list
    // into two halves.
    // Slow/fast pointers find the middle. Then the circle is
    // broken and each half becomes its own circular list.
    // Returns an array {firstHalfHead, secondHalfHead}.
    // For an odd number of nodes, the first half has one extra.
    // Time complexity: O(n)  |  Space: O(1)
    // ============================================================
    public static CNode[] splitIntoTwoHalves(CNode head) {
        if (head == null) {
            return new CNode[]{null, null};
        }
        if (head.next == head) { // single node
            return new CNode[]{head, null};
        }
        CNode slow = head;
        CNode fast = head;
        while (fast.next != head && fast.next.next != head) {
            slow = slow.next;
            fast = fast.next.next;
        }
        // slow is now the last node of the first half
        CNode head2 = slow.next;

        // Find the tail of the whole list
        CNode tail = head;
        while (tail.next != head) {
            tail = tail.next;
        }
        slow.next = head;   // close first half
        tail.next = head2;  // close second half
        return new CNode[]{head, head2};
    }
}
