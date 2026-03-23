package com.neetcode150;

import java.util.Arrays;
import java.util.PriorityQueue;

public class Leetcode1792 {
    public static void main(String[] args) {
        int[][] classes = {{2,4},{3,9},{4,5}, {2,10}};
        int extra = 4;

        double avg = maxAverageRatio(classes, extra);
        System.out.println(avg);
    }

    public static double maxAverageRatio(int[][] classes, int extraStudents) {
        int n = classes.length;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
//            return (int) ((double) gain(b) - gain(a));
            return Double.compare(gain(b), gain(a));
        });

        pq.addAll(Arrays.asList(classes));

        while(extraStudents-- > 0) {
            int[] rem = pq.remove();
            rem[0] += 1;
            rem[1] += 1;
            pq.add(rem);
        }

        double avg = 0d;
        while(!pq.isEmpty()) {
           int[] rem = pq.remove();
           avg += (double) rem[0] / rem[1];
        }

        return avg / (n * 1d);
    }

    private static double gain(int[] c) {
        return (double) (c[0] + 1) / (c[1] + 1) - (double) c[0] / c[1];
    }
}
