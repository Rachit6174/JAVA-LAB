public class Q3 {

    static class Node {
        int val;
        Node next;
        Node prev;

        Node(int val) {
            this.val = val;
            this.next = null;
            this.prev = null;
        }
    }

    public Node insertAfterK(Node head, int k) {

        Node temp = head;
        int count = 1;

        // Reach kth node
        while (temp != null && count < k) {
            temp = temp.next;
            count++;
        }

        // K is greater than list length
        if (temp == null) {
            return head;
        }

        // Create new node
        Node curr = new Node(999);

        Node nextNode = temp.next;

        // Connect new node
        curr.prev = temp;
        curr.next = nextNode;

        temp.next = curr;

        if (nextNode != null) {
            nextNode.prev = curr;
        }

        return head;
    }

    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.prev = head;
        head.next.next = new Node(30);
        head.next.next.prev = head.next;

        Q3 obj = new Q3();

        head = obj.insertAfterK(head, 2);

        // Print linked list
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }
}