package com.recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Permutations {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        List<Integer> ds = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        boolean freq[] = new boolean[arr.length];
        // Approach 1 with more space complexity
        func1(arr, ds, ans, freq);

        // Approach 2 with less space
//        func2(arr, ans, 0);
        System.out.println(ans);
    }

    private static void func1(int[] arr, List<Integer> ds, List<List<Integer>> ans, boolean[] freq){
        if(ds.size() == arr.length){
            ans.add(new ArrayList<>(ds));
            return ;
        }

        for(int i = 0;i < arr.length; i++){
            if(!freq[i]){
                ds.add(arr[i]);
                freq[i] = true;
                func1(arr, ds, ans, freq);
                freq[i] = false;
                ds.remove(ds.size() - 1);
            }
        }
    }

    private static void func2(int[] arr, List<List<Integer>> ans, int indx){
        if(indx == arr.length){
            List<Integer> temp = new ArrayList<>();
            for(int ele:arr) temp.add(ele);

            ans.add(new ArrayList<>(temp));
        }

        for(int i = indx; i < arr.length; i++){
            swap(arr, i, indx);
            func2(arr, ans, indx + 1);
            swap(arr, i, indx);
        }
    }

    private static void swap(int[] arr, int l, int r){
        int temp = arr[l];
        arr[l] = arr[r];
        arr[r] = temp;
    }
}
