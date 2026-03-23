package com.heap;

import java.util.PriorityQueue;

public class MaxProductAfterKIncrementsLeetcode {
    public static void main(String[] args) {
        int arr[] = {24,5,64,53,26,38};
        int k = 54;
        int n = arr.length;

        int ans = MaxProductAfterKIncrements(arr, n, k);
        System.out.println(ans);
    }

    private static int MaxProductAfterKIncrements(int[] nums, int n, int k){
        int mod = 1000000007;
        if(n == 1){
            return nums[0] + k;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int ele: nums){
            pq.add(ele);
        }

        int increment = 0;
        while(k > 0){
            int firstMin = pq.remove();
            int secMin = pq.remove();
            pq.add(secMin);
            increment = Math.min(k, (secMin - firstMin) + 1);
            firstMin += increment;
            pq.add(firstMin);
            k -= increment;
        }
        int product = 1;
        while(!pq.isEmpty()){
            product = (product * pq.remove()) % mod;
        }

        return (int)product;
    }
}
