import java.util.*;

public class Q8 {

    static class Node {
        int val;
        Node next;
        Node prev;

        Node(int val) {
            this.val = val;
        }
    }

    static boolean isPalindrome(Node head) {
        if (head == null) return true;   // empty list

        // Move right pointer to the tail
        Node left = head;
        Node right = head;
        while (right.next != null) {
            right = right.next;
        }

        // Stop when pointers meet (odd length) or cross (even length)
        while (left != right && left.prev != right) {
            if (left.val != right.val) {
                return false;
            }
            left = left.next;
            right = right.prev;
        }
        return true;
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

        if (isPalindrome(head)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
        sc.close();
    }
}