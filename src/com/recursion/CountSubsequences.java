package com.recursion;

import java.util.ArrayList;
import java.util.List;

public class CountSubsequences {
//    static List<List<Integer>> ans = new ArrayList<>();
    public static void main(String[] args) {
        int[] arr = {1,2,4,7};
        List<List<Integer>> ans = new ArrayList<>();
        subsequences(arr, new ArrayList<Integer>(), 0, 0, 7, ans);
//        System.out.println(ans);
        for(List<Integer> list: ans){
            System.out.println(list);
        }
    }

    private static void subsequences(int[] arr, ArrayList<Integer> list, int cnt,
                                     int sum, int target, List<List<Integer>> ans){
        if(cnt == arr.length){
            if(sum == target){
                ans.add(new ArrayList<>(list));
            }
            return;
        }
        list.add(arr[cnt]);
//        sum += arr[cnt];
        subsequences(arr, list, cnt+1, sum+arr[cnt], target, ans);

        list.remove(list.size() - 1);
//        sum -= arr[cnt];
        subsequences(arr, list, cnt+1, sum, target, ans);
    }
}
