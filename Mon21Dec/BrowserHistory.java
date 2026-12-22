package Mon21Dec;

import java.util.*;
class Node {
    String url;
    Node next;
    Node prev;
}

public class BrowserHistory {
    Node curr;

    public BrowserHistory(String homepage) {
        curr = new Node();
        curr.url = homepage;
        curr.next = null;
        curr.prev = null;
    }

    public void visit(String url) {
        Node newNode = new Node();
        newNode.url = url;
        curr.next = newNode;
        newNode.prev = curr;
        newNode.next = null;
        curr = newNode;
    }

    public String back(int steps) {
        while (steps > 0 && curr.prev != null) {
            curr = curr.prev;
            steps--;
        }
        return curr.url;
    }

    public String forward(int steps) {
        while (steps > 0 && curr.next != null) {
            curr = curr.next;
            steps--;
        }
        return curr.url;
    }

    public static void main(String[] args) {
        BrowserHistory browserHistory = new BrowserHistory("leetcode.com");
        browserHistory.visit("youtube.com");
        browserHistory.visit("google.com");
        browserHistory.visit("facebook.com");
        System.out.println(browserHistory.back(1));    // facebook.com
        System.out.println(browserHistory.back(1));    // google.com
        System.out.println(browserHistory.forward(1)); // facebook.com
        browserHistory.visit("linkedin.com");
        System.out.println(browserHistory.forward(2)); // linkedin.com
        System.out.println(browserHistory.back(2));    // google.com
        System.out.println(browserHistory.back(7));    // leetcode.com
    }
}