package Tue22Dec;
import java.util.*;

import java.util.Stack;

public class Q4 {

    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!st.empty() && st.peek() == ch) {
                st.pop();
            } else {
                st.push(ch);
            }
        }

        StringBuilder ans = new StringBuilder();

        while (!st.empty()) {
            ans.append(st.pop());
        }

        return ans.reverse().toString();
    }

    public static void main(String[] args) {
        Q4 obj = new Q4();
        String s = "abbaca";

        System.out.println(obj.removeDuplicates(s));
    }
}