package com.array.sorting;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class waveArray {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(7, 3, 5, 1, 2, 4);
        wave(list);
        System.out.println(list);
    }

    private static void wave(List<Integer> list){
        Collections.sort(list);
        int n = list.size();
        for(int i = 0; i < n - 1; i+=2) {
            swap(list, i, i + 1);
        }

        /*
        If we want to do it in O(n), ans wont be in lexicographical order

        for(int i = 1; i < n; i+=2){
            if(list.get(i) > list.get(i - 1)){
                swap(list, i, i-1);
            }

            if(i < n-1 && list.get(i) > list.get(i + 1)){
                swap(list, i, i+1);
            }
        }
         */
    }

    private static void swap(List<Integer> list, int i, int j){
        int temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
}
