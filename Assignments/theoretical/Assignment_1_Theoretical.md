# Data Structure Assignment 1 - Theoretical Questions

**Name: Muhannad Alhazmi - Cyber Security - G3**

## Question: What are the differences between Singly Linked List, Circular Linked List, and Doubly Linked List in terms of uses, pros, and cons?

A linked list is a linear data structure where each element (node) stores its data and a reference to the next node. The three types differ in how those references are connected:

- **Singly Linked List:** each node has `data` and `next` only.
  `head -> [1| ] -> [2| ] -> [3|null]`
- **Circular Linked List:** each node has `data` and `next`, but the last node's `next` points back to the head instead of `null`.
  `head -> [1| ] -> [2| ] -> [3| ] --+ (back to head)`
- **Doubly Linked List:** each node has `prev`, `data`, and `next`.
  `null <- [1| ] <-> [2| ] <-> [3| ] -> null`

---

## 1. Singly Linked List

### Pros

- **Less memory per node:** only one pointer (`next`), so it uses less memory than a doubly linked list.
- **Simple to implement and understand:** one pointer to maintain on insert/delete.
- **Dynamic size:** grows and shrinks at runtime, unlike arrays.
- **Easy insertion/deletion at the head:** O(1) if a head pointer is kept.
- **Fast traversal in one direction** with a small memory overhead.

### Cons

- **One-direction traversal only:** you cannot go backwards from a node; to find a previous element you must start again from the head.
- **Deleting a node requires the previous node:** you cannot reach the previous node from the node itself.
- **No reverse traversal** unless the list is copied or reversed first.
- **Sequential access:** reaching the i-th element takes O(i) time; no random access like arrays.
- **Extra memory for pointers** and no contiguous storage (worse cache performance than arrays).

### Uses

- Simple dynamic lists, stacks, and queues (internal implementation).
- Polynomial representation and sparse matrices (where most elements are zero).
- Adjacency lists in graphs (neighbors of a vertex).
- Undo systems that only need to go one way (e.g. simple history stacks).
- When memory is limited and only forward traversal is needed.

---

## 2. Circular Linked List

### Pros

- **No null end:** you can start from any node and keep going around; the tail points back to the head.
- **Efficient access to the last node from the head** (with a singly circular list, the node after the tail is the head, so with only a tail pointer both ends are reachable in O(1)).
- **Good for repeating tasks:** processes keep cycling without a special "restart" condition.
- **Less memory than a doubly linked list:** still only one pointer per node.
- **Insertion/deletion at the beginning and end can be efficient** when a tail pointer is maintained.

### Cons

- **Risk of infinite loops:** forgetting to stop when back at the head causes endless traversal; bugs are harder to spot.
- **More complex logic:** edge cases (empty list, single node pointing to itself) need care.
- **Still one-direction** (in the singly circular form): cannot traverse backwards.
- **Debugging/printing is trickier:** you must stop after one full circle instead of stopping at `null`.
- **Harder to check if the list is empty/finished** without extra bookkeeping (a size counter or a tail pointer).

### Uses

- **Round-robin CPU scheduling** in operating systems: each process gets a time slice, then the CPU moves to the next process in the circle.
- **Multiplayer turn-based games:** players take turns in a circle.
- **Rotating buffers / ring buffers** and continuous media streaming.
- Applications that repeatedly cycle through a set of items (e.g. rotating menus, playlists on repeat).
- Real-time systems where tasks are visited repeatedly in a fixed order.

---

## 3. Doubly Linked List

### Pros

- **Bidirectional traversal:** can move forward (`next`) and backward (`prev`) from any node.
- **Easy reverse traversal** and easy access to both neighbours of a node.
- **Insertion/deletion is easier anywhere** once you have the node: no need to search for the previous node, because `prev` is stored. Deleting the current node is O(1).
- **Can be traversed from either end** (head or tail), which helps deque (double-ended queue) operations.
- **No need to keep a separate tail search** for many operations.

### Cons

- **More memory per node:** two pointers (`prev` and `next`) instead of one, in every node.
- **More complex implementation:** every insert/delete must update two pointers in the neighbours (`next` and `prev`); more chances for bugs.
- **Slightly more overhead** in time and code complexity for simple cases where backward movement is never needed.
- **Still sequential access:** like the other lists, it cannot jump directly to the i-th element.
- **Memory is wasted** (the extra pointer in every node) if the application only traverses forward.

### Uses

- **Deques (double-ended queues)** and structures needing insertion/deletion at both ends.
- **Browser/history navigation:** forward and backward buttons (back/forward history).
- **Undo/redo systems** in text editors (move back and forth through states).
- **LRU cache** implementation (combined with a hash map): doubly linked list orders entries by recency and allows O(1) removal of any node.
- **Text editors** (cursor moving left/right through characters) and games where you move both directions.

---

## 4. Summary Comparison Table

| Aspect | Singly Linked List | Circular Linked List | Doubly Linked List |
| --- | --- | --- | --- |
| Pointers per node | 1 (`next`) | 1 (`next`) | 2 (`prev`, `next`) |
| Last node points to | `null` | Head | `null` |
| Traversal direction | Forward only | Forward only (loops) | Forward and backward |
| Reverse traversal | Not possible directly | Not possible directly | Easy using `prev` |
| Memory per node | Lowest | Low (same as singly) | Highest (extra pointer) |
| Insert/delete at a known node | Needs previous node | Needs previous node | O(1), neighbours known |
| Main risk | One-way only | Infinite loop if not stopped | More pointers to maintain |
| Typical use | Simple lists, stacks, adjacency lists | Round-robin scheduling, turn-based games | Deque, browser history, undo/redo, LRU cache |

**Conclusion:** Choose a singly linked list when memory is important and only forward movement is needed. Choose a circular linked list when the process naturally repeats in a cycle (round-robin). Choose a doubly linked list when you need to move backwards or insert/delete at any known node efficiently, accepting the extra memory cost.
