import java.util.*;
class Q2 {
      static class Node {
        int data;
        Node prev;
        Node next;
         Node(int data) {
            this.data = data;
            prev = null;
            next = null;
        }
    }
     static Node head = null;
    static void insertFirst(int x) {
        Node n = new Node(x);
        if (head != null) {
            n.next = head;
            head.prev = n;
        }
        head = n;
    }
    static void insertLast(int x) {
        Node n = new Node(x);
        if (head == null) {
            head = n;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = n;
        n.prev = temp;
    }
    static void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    static void reverseDisplay() {
        Node temp = head;
        if (temp == null) return;
        while (temp.next != null) {
            temp = temp.next;
        }
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        insertFirst(10);
        insertLast(20);
        insertLast(30);
        insertLast(40);
        insertLast(50);
        display();
        reverseDisplay();
    }
}