package com.array.sorting;

import java.util.Arrays;

public class MergeIntervals {
    public static void main(String[] args) {
        int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};
        int[][] ans = mergeIntervals(intervals);
        
        for(int[] arr: ans){
            System.out.println(arr[0] + " " + arr[1]);
        }
    }

    private static int[][] mergeIntervals(int[][] intervals) {
        int n = intervals.length;
        Arrays.sort(intervals, (a1, a2) -> a1[0] - a2[0]);
        int[][] ans = new int[n][2];
        for(int i = 0; i < n; i++) {
            Arrays.fill(ans[i], -1);
        }

        int end = intervals[0][1];
        int st = intervals[0][0];

        int cnt = 0;
        for(int i = 1; i < n; i++) {
            if(intervals[i][0] <= end) {
                end = Math.max(end, intervals[i][1]);
            } else {
                ans[cnt][0] = st;
                ans[cnt][1] = end;
                st = intervals[i][0];
                end = intervals[i][1];
                cnt++;
            }
        }

        ans[cnt][0] = st;
        ans[cnt][1] = end;

        int[][] res = new int[cnt][2];

        for(int i = 0 ; i < cnt; i++) {
            res[i][0] = ans[i][0];
            res[i][1] = ans[i][1];
        }

        return res;
    }
}
