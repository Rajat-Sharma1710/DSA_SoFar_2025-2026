package com.array;

import java.util.ArrayList;
import java.util.List;

// print pascal's triangle having n rows
public class PascalTriangleVariation3 {
    public static void main(String[] args) {
        int n = 6;
        List<List<Long>> list = pascal(n);
        System.out.println(list);
    }

    private static List<List<Long>> pascal(int rows){
        List<List<Long>> finalList = new ArrayList<>();

        List<Long> list = null;
        for(int row = 1; row <= rows; row++){
            list = new ArrayList<>();
            long ans = 1;
            list.add(1L);
            for(int i = 1; i < (row - 1); i++){
                ans = ans * (row - i);
                ans = ans / i;
                list.add(ans);
            }
            if(row != 1)
                list.add(1L);
            finalList.add(list);
        }
        return finalList;
    }
}
