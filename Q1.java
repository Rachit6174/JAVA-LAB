import java.util.*;
class Node{
 int val;
 Node next;
 Node prev;
}
public class Q1{
    public static void main(String[]args){
        Node head = null, prev = null;
        for(int i = 1; i<= 5; i++){
            //craete node
            Node newNode = new Node();
            newNode.next = null; newNode.prev = null;
            newNode.val = i*10;
            if(head == null){
                head = newNode;
                newNode.prev = prev;
                if(prev!=null) prev.next = newNode;
                prev = newNode;
            }

        }
    }
    static void printForward(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.println(temp.val + "<->");
            temp = temp.next;
        }
        System.out.println( "null");
    }
    static void printBackward(Node head){
        Node tail = null;
        Node temp = head;
        while(temp.next!=null){
            System.out.println(temp.val + "<->");
            temp = temp.next;
            tail = temp;
        }
        Node temp1 = tail;
        while(temp1!= null){
            System.out.println(temp1.val + "<->");
            temp1 = temp1.prev;
        }
        System.out.println( "null");
    }
}