package com.neetcode150.stacksAndQueues;

import java.util.Stack;

public class Histogram {
    public static void main(String[] args) {
        int[] heights = {2,1,5,6,2,3};
        int res = largestRec(heights);
        System.out.println(res);
    }

    private static int largestRec(int[] heights) {
        int n = heights.length;
        Stack<int[]> st = new Stack<>();
        st.push(new int[]{0,heights[0]});

        int res = 0;
        for(int i = 1; i < n; i++) {
            int backIndx = i;
            while(!st.isEmpty() && st.peek()[1] > heights[i]) {
                int[] rem = st.pop();
                backIndx = rem[0];
                res = Math.max(res, (i - rem[0]) * rem[1]);
            }

            st.push(new int[]{backIndx, heights[i]});
        }

        while(!st.isEmpty()) {
            int[] rem = st.pop();
            res = Math.max(res, (n - rem[0]) * rem[1]);
        }

        return res;
    }
}
