package com.neetcode150.greedyAndIntervals;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class HandsOfStraight {
    public static void main(String[] args) {
        int[] hand = {1,2,2,3,3,4,4,5};
        int groupSize = 4;
        boolean ans = isStraightHand(hand, groupSize);
        System.out.println(ans);
    }

    public static boolean isStraightHand(int[] hand, int groupSize) {
        int n = hand.length;
        if(n % groupSize != 0) return false;
        Map<Integer, Integer> map = new HashMap<>();
        for(int ele: hand) {
            map.put(ele, map.getOrDefault(ele, 0) + 1);
        }

        Arrays.sort(hand);
        int cnt = 0;
        int i = 0;
        int temp;
        while(i < n) {
            temp = hand[i];
            if(!map.containsKey(temp)) {
                i++;
                continue;
            }
            while(cnt < groupSize) {
                cnt++;
                if(map.containsKey(temp)) {
                    if(map.get(temp) == 1) {
                        map.remove(temp);
                    } else {
                        map.put(temp, map.get(temp) - 1);
                    }
                } else {
                    return false;
                }
                temp++;
            }

            cnt = 0;
            i++;
        }
        return true;
    }
}
