package com.neetcode150.stacksAndQueues;

import java.util.Stack;

public class DailyTemperature {
    public static void main(String[] args) {
        int[] temp = {73, 74, 75, 71, 69, 72, 76, 73};
        int[] res = dailyTemperatures(temp);

        for (int ele : res) System.out.print(ele + " ");
    }

    public static int[] dailyTemperatures(int[] temp) {
        int n = temp.length;
        int[] res = new int[n];

        Stack<int[]> st = new Stack<>();
        res[n - 1] = 0;
        st.push(new int[]{temp[n - 1], 0});

        for(int i = n - 2; i >= 0; i--) {
            int min = 0;

            while(!st.isEmpty() && temp[i] > st.peek()[0]) {
                min += st.pop()[1] + 1;
            }

            if(st.isEmpty()) {
                res[i] = 0;
            } else {
                res[i] = min + 1;
            }

            st.push(new int[]{temp[i], min});
        }

        return res;
    }
}