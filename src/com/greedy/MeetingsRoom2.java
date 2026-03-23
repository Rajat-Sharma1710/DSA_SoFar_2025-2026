package com.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class MeetingsRoom2 {
    public static void main(String[] args) {
        int[][] arr = {{7, 10}, {4, 19},
                        {19, 26},{14, 16},{13, 18},{16, 21}};
        int[][] arr1 = {{0, 30}, {5, 10}, {15, 20}};

        int maxRooms = meetings(arr);

        System.out.println(maxRooms);
    }

    private static int meetings(int[][] arr) {
        Arrays.sort(arr, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return o1[1] - o2[1];
            }
        });
        int endTime = arr[0][1];
        int maxRooms = 1;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(arr[0][1]);
        for(int i = 1; i < arr.length; i++){

            if(arr[i][0] >= endTime){
                endTime = arr[i][1];
                pq.add(arr[i][1]);
            } else if(!pq.isEmpty() && pq.peek() <= arr[i][0]) {
                pq.poll();
                pq.add(arr[i][1]);
            }
            else {
                maxRooms++;
                if(arr[i][1] > endTime){
                    pq.add(arr[i][1]);
                    endTime = arr[i][1];
                }
            }
        }
        return maxRooms;
    }
}
