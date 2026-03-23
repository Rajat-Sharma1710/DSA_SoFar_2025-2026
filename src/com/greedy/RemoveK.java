package com.greedy;

import java.util.Stack;

public class RemoveK {
    public static void main(String[] args) {
        String s = "10";
        String ans = func(s, 1);
        System.out.println(ans);
    }

    private static String func(String num, int k) {
        int n = num.length();
        if(n == k) return "0";
        Stack<Character> st = new Stack<>();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++) {
            char ch = num.charAt(i);

            while(k > 0 && !st.isEmpty() && st.peek() - '0' > ch - '0') {
                st.pop();
                k--;
            }
            st.push(ch);
        }

        while(k-- > 0) st.pop();
        if(st.isEmpty()) return "0";
        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        sb = sb.reverse();
        int i = 0;
        while(i <sb.length() && sb.charAt(i) == '0') i++;

        return sb.substring(i);
    }
}
