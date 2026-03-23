package com.allTypes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class VariableCheck {
    public static void main(String[] args) {
        /*
        1. [[26,39],[46,47],[9,33],[6,33],[28,40],[37,39],[14,45],[13,40],[14,17],[12,39]]
        2. [[6,30],[32,35],[11,39],[14,18],[8,14],[39,41],[11,21],[16,22]]
        3. [[37,40],[16,19],[20,25],[3,55],[16,38],[2,44],[54,58],[14,24],[13,21]]
        4. [[22,31],[7,42],[30,46],[9,33],[9,18],[23,39],[4,8],[18,19]]
        First I was assuming that the last arr sec member is the max days which might be not
        Second, We need to keep track of max End days as there could be possible that
        meetings[i][0] > meetings[i-1][1] but we cannot directly subtract it.
         */
        int days = 48;
        int[][] meetings = {{26,39},{46,47},{9,33},{6,33},{28,40},{37,39},{14,45},{13,40},{14,17},{12,39}};
        Arrays.sort(meetings, (o1, o2) -> (o1[0] == o2[0]) ? o1[1] - o2[1] : o1[0] - o2[0]);
        for(int[] arr: meetings){
            System.out.println(arr[0] + " " + arr[1]);
        }
        System.out.println(func(days, meetings));

    }

    private static int func(int days, int[][] meetings){

        int ans = 0;
        if(meetings.length == 1){
            ans = days - (meetings[0][1] - meetings[0][0] + 1);
            return ans;
        }
        ans += meetings[0][0] - 1;
        int maxDays = meetings[0][1];
        int secMaxDays = 0;
        for(int i = 1; i < meetings.length; i++){
            /* if maxEndDays are greater, smaller end days are already included
               in that
            */
            if(meetings[i][1] <= maxDays) continue;
            if(meetings[i][1] > maxDays){
                secMaxDays = maxDays;
                maxDays = meetings[i][1];
            }

            if(secMaxDays < meetings[i][0] && meetings[i][0] > meetings[i-1][1]){
                ans += (meetings[i][0] - secMaxDays - 1);
            }
        }
        // didn't think of this case where the last interval's end might not be the max
        ans+= (days - maxDays);
        return ans;
    }
}
