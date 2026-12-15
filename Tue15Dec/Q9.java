import java.util.Scanner;

public class Q9 {

    static class Node {
        int val;
        Node next;
        Node prev;

        Node(int val) {
            this.val = val;
        }
    }

    static void findPairs(Node head, Node tail, int target) {
        Node left = head;
        Node right = tail;
        boolean found = false;

        // Stop when pointers meet or cross
        while (left != null && left != right && left.prev != right) {
            long sum = (long) left.val + right.val;   // avoids int overflow

            if (sum == target) {
                System.out.println("(" + left.val + ", " + right.val + ")");
                found = true;
                left = left.next;
                right = right.prev;
            } else if (sum < target) {
                left = left.next;
            } else {
                right = right.prev;
            }
        }

        if (!found) {
            System.out.println("No pairs found");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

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

        int target = sc.nextInt();

        findPairs(head, tail, target);
        sc.close();
    }
}
