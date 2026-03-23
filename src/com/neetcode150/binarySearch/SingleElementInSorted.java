package com.neetcode150.binarySearch;

public class SingleElementInSorted {
    public static void main(String[] args) {
        int[] nums = {3,3,7,7,10,11,11};
        int ans = findSingleEle(nums);
        System.out.println(ans);
    }

    private static int findSingleEle(int[] nums) {
        int n = nums.length;
        int lo = 0, hi = n - 1;

        while(lo <= hi) {
            int mid = (lo + ((hi - lo) / 2));
            if(mid == 0 || mid == n - 1) return nums[mid];

            // first occurrence...
            if(nums[mid] == nums[mid + 1]) {
                int remEleOnRight = hi - mid;
                if((remEleOnRight % 2) == 1) {
                    hi = mid - 1;
                } else {
                    // we also need to skip the next occurrence of the element..
                    lo = mid + 2;
                }
            } else if(nums[mid] == nums[mid - 1]) {
                int remEleOnRight = hi - mid;
                if((remEleOnRight % 2) == 0) {
                    hi = mid - 2;
                } else {
                    lo = mid + 1;
                }
            } else {
                return nums[mid];
            }
        }

        return -1;
    }
}
