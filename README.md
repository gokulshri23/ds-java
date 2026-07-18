# Data Structure Visualizer (Java)

A small console program that builds and operates on three core data
structures — a stack, a queue, and a singly linked list — printing the
structure's state after every single operation, so the mechanics of each
one are visible step by step.

Built to make data structures theory from class actually stick, by
watching each push/pop/enqueue/dequeue/insert/delete change the structure
in real time.

## What it does

- **Stack** — pushes 10, 20, 30, then pops and peeks, printing the stack
  after each step (Last-In-First-Out).
- **Queue** — enqueues 1, 2, 3, then dequeues and peeks, printing the
  queue after each step (First-In-First-Out).
- **Linked List** — a hand-written singly linked list with `insertEnd`
  and `deleteValue`, printing the full chain after each change.

## How to run

```bash
javac DSVisualizer.java
java DSVisualizer
```

## Tech stack

Java (uses `java.util.ArrayDeque` for the stack/queue, and a hand-written
`Node`/`LinkedList` class to show the pointer logic explicitly).

## Possible next steps

- Add a binary search tree with in-order traversal printing.
- Take user input from the console instead of hard-coded operations.
