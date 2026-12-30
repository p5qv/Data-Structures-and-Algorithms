# Assignments

**مهند الحزمي - Cyber Security - G3**
(Muhannad Alhazmi - Cyber Security - G3)

Data Structures coursework: Assignment 1 (Arrays & Linked Lists) and Assignment 2 (Stacks, Queues & Graphs).

## Structure

```
Assignments/
├── README.md
├── assignment_1/            <- package assignment_1 (Assignment 1 code)
│   ├── ArrayQuestions.java
│   ├── SinglyLinkedListQuestions.java
│   ├── DoublyLinkedListQuestions.java
│   ├── CircularLinkedListQuestions.java
│   └── MainAssignment1.java
├── assignment_2/            <- package assignment_2 (Assignment 2 code)
│   ├── StackQuestions.java
│   ├── QueueQuestions.java
│   └── MainAssignment2.java
└── theoretical/             <- theoretical questions (PDF + editable Markdown source)
    ├── Assignment_1_Theoretical.pdf / .md
    └── Assignment_2_Theoretical.pdf / .md
```

## Theoretical Questions

- **Assignment 1:** Differences between Singly, Circular, and Doubly Linked Lists (uses, pros, cons) — `theoretical/Assignment_1_Theoretical.pdf`
- **Assignment 2:** Differences between Adjacency List and Adjacency Matrix — `theoretical/Assignment_2_Theoretical.pdf`

## Lab Questions Answered (all of them)

**Assignment 1 (`assignment_1` package):**
Q1 Clone an array · Q2 Remove a random element · Q3 Remove a specific element · Q4 Reverse an array ·
Q5 Concatenate two linked lists · Q6 Rotate right by k · Q7 Search (position) in singly list ·
Q8 Find index (0-based, -1 if not found) · Q9 Remove at position (singly) ·
Q10 Remove duplicates (doubly) · Q11 Reverse traversal (doubly) · Q12 Search (doubly) ·
Q13 Insert at position (circular) · Q14 Delete at position (circular) · Q15 Search (circular) · Q16 Split circular list into two halves

**Assignment 2 (`assignment_2` package):**
Q1 Reverse string using Stack · Q2 Sort stack using another stack · Q3 Reverse a queue ·
Q4 Min priority queue (smallest dequeued first) · Q5 Merge two sorted queues

## How to Run (from this folder)

```bash
javac assignment_1/*.java assignment_2/*.java
java assignment_1.MainAssignment1
java assignment_2.MainAssignment2
```

## Notes

- Each question is marked with a comment block (`// Q1: ...`) in the code.
- Positions in linked-list questions are **1-based** unless stated otherwise (Q8 index is 0-based, as asked).
- Requires Java 8 or newer. No external libraries are used.
