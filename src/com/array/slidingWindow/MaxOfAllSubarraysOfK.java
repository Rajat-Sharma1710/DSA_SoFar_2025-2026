package com.array.slidingWindow;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class MaxOfAllSubarraysOfK {
    public static void main(String[] args) {
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        ArrayList<Integer> list = func(arr, arr.length, 3);
        System.out.println(list);
    }

    private static ArrayList<Integer> func(int[]arr, int n, int k){
        Deque<Integer> que = new ArrayDeque<>();
        ArrayList<Integer> list = new ArrayList<>();
        que.addLast(arr[0]);
        for(int i = 1; i < k; i++){
            que.addLast(Math.max(que.peekFirst(), arr[i]));
        }

        int i = 1, j = k;
        while(j < n){
            int first = que.peekFirst();
            list.add(first);
            if(first == arr[i - 1]){
                que.pollFirst();
            }

            while(!que.isEmpty() && que.peekLast() < arr[j]){
                que.pollLast();
            }
            que.addLast(arr[j]);
            i++; j++;
        }
        return list;
    }
}
