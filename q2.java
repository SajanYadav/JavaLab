import java.util.Scanner;
public class q2 {
    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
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
        int y = scanner.nextInt();

        Node newHead = new Node(x);
        newHead.next = head;
        if (head != null) {
            head.prev = newHead;
        } else {
            tail = newHead;
        }
        head = newHead;

        Node newTail = new Node(y);
        newTail.prev = tail;
        if (tail != null) {
            tail.next = newTail;
        } else {
            head = newTail;
        }
        tail = newTail;

        StringBuilder output = new StringBuilder();
        Node current = head;
        while (current != null) {
            if (output.length() > 0) {
                output.append(' ');
            }
            output.append(current.data);
            current = current.next;
        }
        System.out.println(output);
        scanner.close();
    }
}