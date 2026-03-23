package com.recursion;

import java.util.Arrays;
import java.util.Stack;

public class ReverseStack {
    public static void main(String[] args) {
        int n = 5;
        Stack<Integer> st = new Stack<>();
        while(n!=0){
            st.push(n--);
        }
        System.out.println("Initial Stack");
        System.out.println(Arrays.toString(st.toArray()));

        System.out.println();
        reverse(st, 5);

        System.out.println("After reverse");
        System.out.println(Arrays.toString(st.toArray()));
    }

    private static void reverse(Stack<Integer> st, int n){
        if(n == 0){
            return;
        }
        int temp = st.pop();
        reverse(st, n-1);
        insertAtLast(st, temp);
    }

    private static void insertAtLast(Stack<Integer> st, int temp){
        if(st.isEmpty()){
            st.push(temp);
            return;
        }

        int popped = st.pop();
        insertAtLast(st, temp);
        st.push(popped);
    }
}
