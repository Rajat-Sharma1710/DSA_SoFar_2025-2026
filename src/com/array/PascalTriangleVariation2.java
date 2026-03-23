package com.array;

import java.util.ArrayList;
import java.util.List;

// find the nth row of pascal's triangle
public class PascalTriangleVariation2 {
    public static void main(String[] args) {
        int n = 8;
        List<Long> list = pascal(n);
        System.out.println(list);
    }

    private static List<Long> pascal(int row){
        List<Long> list = new ArrayList<>();

        long ans = 1;
        list.add(1L);
        for(int i = 1; i < (row - 1); i++){
            ans = ans * (row - i);
            ans = ans / i;
            list.add(ans);
        }
        list.add(1L);

        return list;
    }
}
