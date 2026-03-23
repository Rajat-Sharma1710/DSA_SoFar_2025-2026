package com.array.sorting;

import java.util.*;

public class SortColors {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(2,0,1,1,0,2,2,2,1,0,2,1);

        func(list);
        System.out.println(list);
    }

    private static void func(List<Integer> list){
        Collections.sort(list, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1 - o2;
            }
        });
    }
}
