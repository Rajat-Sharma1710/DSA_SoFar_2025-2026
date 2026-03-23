package com.bitManipulation;

import java.util.ArrayList;
import java.util.List;

public class JosephusProblem {
    public static void main(String[] args) {
        int n = 5, k = 2;
        josephus(n, k);
    }

    private static int josephus(int n, int k){
        List<Integer> list = new ArrayList<>();
        for(int i = 1; i <= n; i++){
            list.add(i);
        }
        list.remove(k - 1);
        int i = k - 1;
        while(list.size() > 1){
            i = (i + k) % n;
            list.remove(i);
        }

        return list.get(0);
    }
}
