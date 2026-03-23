package com.stack_queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class MaxOfMinOfEveryWindow {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30 , 50, 10, 70, 20};
        int n = arr.length;
        int[] ans = new int[n];
        int max = Integer.MIN_VALUE;
        for(int ele:arr){
            max = Math.max(max, ele);
        }
        ans[0] = max;
        findMinOfEveryWindow(arr, n, ans);

        for(int ele:ans){
            System.out.print(ele + " ");
        }
    }
    private static void findMinOfEveryWindow(int[] arr, int n, int[] ans){
        for(int i = 2; i <= n; i++){
            ans[i - 1] = findMaxOfMinOfSizeK(arr, n, i);
        }
    }

    private static int findMaxOfMinOfSizeK(int[] arr, int n, int k){
        Deque<Integer> deque = new ArrayDeque<>();
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
            if(!deque.isEmpty() && deque.peek() == i - k){
                deque.poll();
            }
            while(!deque.isEmpty() && arr[deque.peekLast()] >= arr[i]){
                deque.removeLast();
            }
            deque.addLast(i);
            if(i >= k - 1){
                max = Math.max(max, arr[deque.peek()]);
            }
        }
        return max;
    }
}
