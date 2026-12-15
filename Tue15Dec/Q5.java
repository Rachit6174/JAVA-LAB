import java.util.*;

public class Q5 {

    static class Node {
        int val;
        Node next;
        Node prev;

        Node(int val) {
            this.val = val;
        }
    }

    static Node reverse(Node head) {
        Node curr = head;
        Node newHead = head;

        while (curr != null) {
            // Swap prev and next
            Node temp = curr.prev;
            curr.prev = curr.next;
            curr.next = temp;

            newHead = curr;     // last node visited becomes the head
            curr = curr.prev;   // old next is now stored in prev
        }
        return newHead;
    }

    static void printList(Node head) {
        for (Node t = head; t != null; t = t.next) {
            System.out.print(t.val + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        System.out.print("Enter values: ");
        for (int i = 0; i < n; i++) {
            Node curr = new Node(sc.nextInt());

            if (head == null) {
                head = tail = curr;
            } else {
                tail.next = curr;
                curr.prev = tail;
                tail = curr;
            }
        }

        System.out.print("Original: ");
        printList(head);

        head = reverse(head);

        System.out.print("Reversed: ");
        printList(head);
        sc.close();
    }
}