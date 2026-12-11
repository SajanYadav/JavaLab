import java.util.Scanner;

public class q3 {
    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static void appendValues(StringBuilder output, Node start, boolean forward) {
        Node current = start;
        boolean first = true;
        while (current != null) {
            if (!first) {
                output.append(' ');
            }
            output.append(current.data);
            first = false;
            current = forward ? current.next : current.prev;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        Node head = null;
        Node tail = null;
        for (int i = 0; i < n; i++) {
            Node newNode = new Node(scanner.nextInt());
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        int x = scanner.nextInt();
        int p = scanner.nextInt();

        Node current = head;
        for (int i = 0; i < p; i++) {
            current = current.next;
        }

        Node newNode = new Node(x);
        Node nextNode = current.next;
        current.next = newNode;
        newNode.prev = current;
        newNode.next = nextNode;
        if (nextNode != null) {
            nextNode.prev = newNode;
        } else {
            tail = newNode;
        }

        StringBuilder forward = new StringBuilder();
        StringBuilder backward = new StringBuilder();
        appendValues(forward, head, true);
        appendValues(backward, tail, false);
        System.out.println(forward);
        System.out.println(backward);
        scanner.close();
    }
}