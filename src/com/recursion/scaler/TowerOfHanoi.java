package com.recursion.scaler;

import java.util.ArrayList;
import java.util.Arrays;

public class TowerOfHanoi {
    public static void main(String[] args) {
        int n = 3;
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        func(n, 1, 3, 2, ans);
        System.out.println(ans);
    }

    private static ArrayList<ArrayList<Integer>> func(int n, int s, int d, int h, ArrayList<ArrayList<Integer>> ans) {
        if(n == 1){
            ans.add(new ArrayList<>(Arrays.asList(n, s, d)));
            return ans;
        }

        func(n - 1, s, h, d, ans);
        ans.add(new ArrayList<>(Arrays.asList(n, s, d)));
        func(n - 1, h, d, s, ans);

        return ans;
    }
}
