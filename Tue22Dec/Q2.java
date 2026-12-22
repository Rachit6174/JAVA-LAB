package Tue22Dec;
import java.util.Stack;

public class Q2 {
    public String reverse(String s) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            st.push(s.charAt(i));
        }

        StringBuilder ans = new StringBuilder();

        while (!st.empty()) {
            ans.append(st.pop());
        }

        return ans.toString();
    }

    public static void main(String[] args) {
        Q2 obj = new Q2();
        String s = "Hello";

        System.out.println(obj.reverse(s));
    }
}