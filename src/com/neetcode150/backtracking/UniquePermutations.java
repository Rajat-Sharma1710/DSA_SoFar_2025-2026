package com.neetcode150.backtracking;

import java.util.ArrayList;

public class UniquePermutations {
    public static void main(String[] args) {
        int[] arr = {0,0,1,9};
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        perm(arr, 0, res);
        System.out.println(res);
    }

    private static void perm(int[] arr, int indx, ArrayList<ArrayList<Integer>> res) {
        if(indx == arr.length) {
            ArrayList<Integer> list = new ArrayList<>();
            for(int ele: arr) list.add(ele);

            res.add(list);
            return;
        }
        for(int i = indx; i < arr.length; i++) {
            if(i > indx && arr[i] == arr[i - 1]) continue;
            swap(arr, indx, i);
            perm(arr, indx + 1, res);
            swap(arr, indx, i);
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
