package com.tuf;

public class SortedRotated {
    public static void main(String[] args) {
        int[] nums = {6,10,6};
        System.out.println(check(nums));
    }

    public static boolean check(int[] nums) {
        int n = nums.length;
        int indx = -1;
        if(nums[0] <= nums[n - 1]) {
            return checkSorted(nums, 0, n - 1);
        }
        for(int i = 1; i < n; i++) {
            if(i != n - 1 && nums[i] <= nums[i - 1] && nums[i] <= nums[i + 1]) {
                indx = i;
                break;
            } else if(i == n - 1 && nums[i] <= nums[i - 1]) {
                indx = i;
            }
        }

        if(indx == -1) {
            for(int i = 1; i < n - 1; i++) {
                if(nums[i] > nums[i - 1] && nums[i] > nums[i + 1]) {
                    indx = i;
                    break;
                }
            }

            if(indx == -1) {
                return checkSorted(nums, 0, n - 1);
            } else {
                return checkSorted(nums, 0, indx)
                        && checkSorted(nums, indx + 1, n - 1);
            }
        } else {
            return checkSorted(nums, 0, indx - 1)
                    && checkSorted(nums, indx + 1, n - 1)
                    && nums[n - 1] <= nums[0];
        }
    }

    private static boolean checkSorted(int[] nums, int st, int end) {
        for(int i = st; i < end + 1; i++) {
            if(i != 0 && nums[i] < nums[i - 1]) {
                return false;
            }
        }

        return true;
    }
}
