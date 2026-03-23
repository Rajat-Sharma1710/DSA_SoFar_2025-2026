package com.neetcode150.binarySearch;

public class KokoEatingBananas {
    public static void main(String[] args) {
        int[] piles = {312884470};
        int ans = minEatingSpeed(piles, 312884469);
        System.out.println(ans);
    }

    public static int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int[] arr = findMax(piles, n);
        if(n == h) return arr[1];

        int lo = 1, hi = arr[1];
//        System.out.println(lo + " " + hi);
        int ans = 0;
        while(lo <= hi) {
            int mid = (lo + (hi - lo) / 2);
            if(findHours(piles, n, mid) <= h) {
                ans = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        return ans;
    }

    private static int findHours(int[] piles, int n, int k) {
        int ans = 0;
        for(int i = 0; i < n; i++) {
            ans += (int) Math.ceil(piles[i] / (k * 1d));
        }
//        System.out.println(ans);
        return ans;
    }

    private static int[] findMax(int[] piles, int n) {
        int max = 0;
        int min = 1000000000;
        for(int ele: piles) {
            max = Math.max(max, ele);
            min = Math.min(min, ele);
        }

        return new int[]{min, max};
    }
}
