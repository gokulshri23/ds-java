/**
 * DSVisualizer.java
 *
 * A small console program that builds and operates on three core data
 * structures - a stack, a queue, and a singly linked list - printing the
 * structure's state after every operation so the mechanics are visible
 * step by step.
 *
 * Compile: javac DSVisualizer.java
 * Run:     java DSVisualizer
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class DSVisualizer {

    // ---------- Singly Linked List ----------
    static class Node {
        int value;
        Node next;
        Node(int value) { this.value = value; }
    }

    static class LinkedList {
        Node head;

        void insertEnd(int value) {
            Node newNode = new Node(value);
            if (head == null) {
                head = newNode;
                return;
            }
            Node current = head;
            while (current.next != null) current = current.next;
            current.next = newNode;
        }

        boolean deleteValue(int value) {
            if (head == null) return false;
            if (head.value == value) {
                head = head.next;
                return true;
            }
            Node current = head;
            while (current.next != null && current.next.value != value) {
                current = current.next;
            }
            if (current.next == null) return false;
            current.next = current.next.next;
            return true;
        }

        void print() {
            StringBuilder sb = new StringBuilder();
            Node current = head;
            while (current != null) {
                sb.append(current.value);
                if (current.next != null) sb.append(" -> ");
                current = current.next;
            }
            System.out.println("Linked List: [" + sb + "]");
        }
    }

    public static void main(String[] args) {

        System.out.println("=========================================");
        System.out.println(" 1. STACK  (Last-In, First-Out)");
        System.out.println("=========================================");
        Deque<Integer> stack = new ArrayDeque<>();
        int[] stackOps = {10, 20, 30};
        for (int val : stackOps) {
            stack.push(val);
            System.out.println("push(" + val + ")  -> stack: " + stack);
        }
        System.out.println("pop()      -> removed " + stack.pop() + ", stack: " + stack);
        System.out.println("peek()     -> top is " + stack.peek());

        System.out.println();
        System.out.println("=========================================");
        System.out.println(" 2. QUEUE  (First-In, First-Out)");
        System.out.println("=========================================");
        Deque<Integer> queue = new ArrayDeque<>();
        int[] queueOps = {1, 2, 3};
        for (int val : queueOps) {
            queue.offer(val);
            System.out.println("enqueue(" + val + ") -> queue: " + queue);
        }
        System.out.println("dequeue()  -> removed " + queue.poll() + ", queue: " + queue);
        System.out.println("peek()     -> front is " + queue.peek());

        System.out.println();
        System.out.println("=========================================");
        System.out.println(" 3. SINGLY LINKED LIST");
        System.out.println("=========================================");
        LinkedList list = new LinkedList();
        int[] listOps = {5, 15, 25, 35};
        for (int val : listOps) {
            list.insertEnd(val);
            System.out.print("insertEnd(" + val + ")  -> ");
            list.print();
        }
        list.deleteValue(15);
        System.out.print("deleteValue(15) -> ");
        list.print();
    }
}
