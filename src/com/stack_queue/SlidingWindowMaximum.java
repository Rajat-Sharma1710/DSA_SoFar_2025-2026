package com.stack_queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class SlidingWindowMaximum {
    public static void main(String[] args) {
        int[] arr = {7, 2, 4};
        int k = 2;

        int[] ans = func(arr, k);
        for(int ele: ans)
            System.out.print(ele + " ");
    }

    private static int[] func(int[] arr, int k) {
        int n = arr.length;
        int[] ans = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();
        int j = 0;
        for(int i = 0; i < n; i++){
            while(!deque.isEmpty() && arr[deque.peekLast()] <= arr[i]){
                deque.removeLast();
            }
            deque.addLast(i);
            if(i - j + 1 == k){
                ans[j] = arr[deque.peekFirst()];
                if(j == deque.peekFirst()){
                    deque.pollFirst();
                }
                j++;
            }
        }
        return ans;
    }
}
