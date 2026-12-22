package Tue22Dec;

import java.util.Stack;

class Q2 {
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
}