package com.array.slidingWindow;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class MaximumOfAllSubarrays {
    public static void main(String[] args) {
        int[] arr = {1,3,-1,-3,5,3,6,7};

        int[] ans = func(arr, 3);
        for(int ele: ans){
            System.out.print(ele + " ");
        }
    }

    private static int[] func(int[] nums, int k){
        Deque<Integer> queue = new ArrayDeque<>();

        int n = nums.length;
        int[] ans = new int[n - k + 1];

        int j = 0, i = 0;
        while(j < n){
            // if windowSize does not hit...
            if(j - i + 1 <= k){
                /*
                if queue is not empty then check the last element
                and remove it if it is smaller than the upcoming
                element otherwise add at last
                */
                if(!queue.isEmpty()){
                    while(!queue.isEmpty() && queue.getLast() < nums[j]){
                        queue.removeLast();
                    }
                    queue.addLast(nums[j]);
                } else {
                    queue.addLast(nums[j]);
                }
                j++;
            } else {
                // if window size hits
                int firstOne = queue.getFirst();
                // answer would be the head of the queue as max
                ans[j - k] = firstOne;
                /*
                if the firstElement is going out of the window then
                remove it from the queue
                */
                if(nums[i] == firstOne){
                    queue.removeFirst();
                }

                /*
                if the upcoming element is greater than the last stored
                element, then remove the last one and add the upcoming one
                to the last
                */
                while(!queue.isEmpty() && queue.getLast() < nums[j]){
                    queue.removeLast();
                }
                queue.addLast(nums[j]);
                j++; i++;
            }
        }
        ans[j - k] = queue.getFirst();
        return ans;
    }
}
