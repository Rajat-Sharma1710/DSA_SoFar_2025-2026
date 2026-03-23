package com.neetcode150.arrays;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.PriorityQueue;

public class SlidingWindowMax {
    public static void main(String[] args) {
        int[] arr = {9,10,9,-7,-4,-8,2,-6};
        int k = 5;
        int[] res = slw(arr, k);

        for(int ele: res) {
            System.out.print(ele + " ");
        }
    }

    private static int[] slw(int[] arr, int k) {
        int n = arr.length;
        Deque<Integer> que = new ArrayDeque<>();
        int[] ans = new int[n - k + 1];
        int cnt = 0;
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < k; i++){
            while(!que.isEmpty() && que.peekLast() < arr[i]){
                que.pollLast();
            }
            que.addLast(arr[i]);
        }

        que.addLast(max);
        ans[cnt++] = (que.peekFirst());

        int i = 1, j = k;
        while(j < n){
            if(que.peekFirst() == arr[i - 1]){
                que.pollFirst();
            }

            while(!que.isEmpty() && que.peekLast() < arr[j]){
                que.pollLast();
            }
            que.addLast(arr[j]);
            ans[cnt++] = que.peekFirst();
            i++; j++;
        }
        return ans;
    }
}
