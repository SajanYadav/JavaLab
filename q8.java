import java.util.Scanner;

class Node {
    int data;
    Node prev, next;

    Node(int data) {
        this.data = data;
    }
}

public class q8 {
    public static boolean isPalindrome(Node head, Node tail) {
        if (head == null || tail == null) {
            return true;
        }

        Node left = head;
        Node right = tail;

        while (left != right && left.prev != right) {
            if (left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.prev;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int N = sc.nextInt();
        Node head = null, tail = null;

        for (int i = 0; i < N; i++) {
            if (!sc.hasNextInt()) {
                break;
            }
            int val = sc.nextInt();
            Node newNode = new Node(val);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        if (isPalindrome(head, tail)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        sc.close();
    }
}