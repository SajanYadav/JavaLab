class Node {
    int val;
    Node next;
    Node prev;
}

public class q1 {
    public static void main(String[] args) {
        int n = 5;
        Node head = null, prev = null;

        for (int i = 1; i <= n; i++) {
            Node newNode = new Node();
            newNode.val = i * 10;
            newNode.next = null;

            if (head == null) {
                head = newNode;
            }

            newNode.prev = prev;
            if (prev != null) {
                prev.next = newNode;
            }
            prev = newNode;
        }
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.val);
            if (curr.next != null) {
                System.out.print(" <-> ");
            }
            curr = curr.next;
        }
    }
}