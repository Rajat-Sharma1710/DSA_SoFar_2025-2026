package com.neetcode150.greedyAndIntervals;

import java.util.*;

public class PartitionLabels {
    public static void main(String[] args) {
        String str = "eaaaabaaec";
        List<Integer> res = partitionLabels(str);
        System.out.println(res);
    }

    public static List<Integer> partitionLabels(String s) {
        int n = s.length();
        Map<Character, int[]> map = new LinkedHashMap<>();

        for(int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if(!map.containsKey(ch)) {
                map.put(ch, new int[]{i, i});
            } else {
                int[] interval = map.get(ch);
                interval[1] = i;
            }
        }

        List<int[]> list = new ArrayList<>(map.values());
        for(int[] arr: list) {
            System.out.println(arr[0] + ", " + arr[1]);

        }
        int i = 1;
        int st = list.get(0)[0], end = list.get(0)[1];
        List<Integer> res = new ArrayList<>();

        while(i < list.size()) {
            if(list.get(i)[0] < end) {
                end = Math.max(end, list.get(i)[1]);
            } else {
                res.add(end - st + 1);
                st = list.get(i)[0];
                end = list.get(i)[1];
            }
            i++;
        }
        res.add(end - st + 1);
        return res;
    }
}
