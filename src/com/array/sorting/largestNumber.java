package com.array.sorting;

import java.util.Arrays;

public class largestNumber {
    public static void main(String[] args) {
        int[] arr = {3, 30, 34, 5, 9};
        int n = arr.length;
        String[] str = new String[n];

        for(int i = 0; i < n; i++){
            str[i] = Integer.toString(arr[i]);
        }

        Arrays.sort(str, (o1, o2) -> (o2 + o1).compareTo(o1 + o2));

        for(String string: str){
            System.out.print(string + " ");
        }
    }
}
