package com.recursion;

import java.util.Stack;

public class MiddleStack {
    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 4, 5, 8};
        Stack<Integer> st = new Stack<>();

        for(int i=arr.length-1; i>=0; i--){
            st.push(arr[i]);
        }
        func(st, 2);

        while(!st.isEmpty()){
            System.out.println(st.pop() + " ");
        }
    }

    private static void func(Stack<Integer> st, int middle){
        if(middle == 1){
            st.pop();
            return ;
        }
        int temp = st.pop();
        func(st, middle - 1);
        st.push(temp);
    }
}
