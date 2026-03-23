package com.neetcode150.greedyAndIntervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InsertIntervals {
    public static void main(String[] args) {
        int[][] intervals = {{1,2},{3,5},{6,7},{8,10},{12,16}};
        int[] newInterval = {2, 8};
        int[][] res = insert(intervals, newInterval);
        for(int[] arr: res) {
            System.out.println(arr[0] + " " + arr[1]);
        }

    }

    public static int[][] insert(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        List<int[]> list = new ArrayList<>();
        list.add(new int[]{intervals[0][0], intervals[0][1]});

        int cnt = 0;
        boolean flag = false;
        for(int i = 1; i < n; i++) {
            if(!flag && newInterval[0] <= intervals[i][0]) {
                flag = true;
                if(list.get(list.size() - 1)[1] >= newInterval[0]) {
                    list.get(list.size() - 1)[1] = Math.max(list.get(list.size() - 1)[1], newInterval[1]);
                } else {
                    list.add(new int[]{newInterval[0], newInterval[1]});
                }
            }
            if(list.get(list.size() - 1)[1] >= intervals[i][0]) {
                list.get(list.size() - 1)[1] = Math.max(list.get(list.size() - 1)[1], intervals[i][1]);
            } else {
                list.add(new int[]{intervals[i][0], intervals[i][1]});
                // list.get(i)[0] = intervals[i][0];
                // list.get(i)[1] = intervals[i][1];
            }
        }

        return list.toArray(new int[0][]);
    }
}
