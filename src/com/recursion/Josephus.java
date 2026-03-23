package com.recursion;

import java.util.ArrayList;
import java.util.List;

public class Josephus {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        for(int i = 1; i <= 5; i++) {
            list.add(i);
        }

        int ans = func(5, 3, list, 0);
        System.out.println(ans);
    }

    private static int func(int n, int k, List<Integer> list, int currentIndx) {
        if(n == 1){
            return list.get(0);
        }

        int indexElementToRemove = (currentIndx + k - 1) % n;
        list.remove(indexElementToRemove);
        n--;
        return func(n, k, list, indexElementToRemove);
    }
}
