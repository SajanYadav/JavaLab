import java.util.Scanner;

class Node {
    int data;
    Node prev, next;

    Node(int data) {
        this.data = data;
        prev = null;
        next = null;
    }
}

class DoublyLinkedList {
    Node head, tail;

    void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }
    void findPairs(int target) {
        Node left = head;
        Node right = tail;

        boolean found = false;

        while (left != null && right != null && left != right && left.prev != right) {

            int sum = left.data + right.data;

            if (sum == target) {
                System.out.println(left.data + " " + right.data);
                found = true;

                left = left.next;
                right = right.prev;
            }
            else if (sum < target) {
                left = left.next;
            }
            else {
                right = right.prev;
            }
        }

        if (!found) {
            System.out.println("-1");
        }
    }
}

public class q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        DoublyLinkedList list = new DoublyLinkedList();

        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            list.insertAtEnd(value);
        }

        int target = sc.nextInt();

        list.findPairs(target);

        sc.close();
    }
}