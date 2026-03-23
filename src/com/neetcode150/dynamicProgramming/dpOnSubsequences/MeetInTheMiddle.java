package com.neetcode150.dynamicProgramming.dpOnSubsequences;

import java.util.ArrayList;
import java.util.List;

/*
    First we need to make 2 Maps and find out the left and right subarray all possible
    subset sums and also the count (count of how much is adding to subset sum)

    Once we get both the maps, next step is to look at the combination of both the maps and
    find out the subset sums from 1 and 2 whose count should be equal to n / 2 and the
    subset sum should be as close as possible to the (total - (firstHalfSum)) to make it min
 */
public class MeetInTheMiddle {
    public static void main(String[] args) {
        int[] arr = {3, 9, 7, 5};
        int n = arr.length;
        int sum = findSum(arr, n);
        List<Integer> list1 = new ArrayList<>();
        findSubsetSum(arr, n / 2, 0, 0, list1);
        System.out.println(list1);
    }

    private static void findSubsetSum(int[] arr, int n, int indx, int sumSoFar, List<Integer> list) {
        if(indx == n) {
            list.add(sumSoFar);
            return;
        }
        findSubsetSum(arr, n, indx + 1, sumSoFar + arr[indx], list);
        findSubsetSum(arr, n, indx + 1, sumSoFar, list);
    }
    private static int findSum(int[] nums, int n) {
        int sum = 0;
        for(int ele: nums) {
            sum += ele;
        }

        return sum;
    }
}
