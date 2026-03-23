package com.array.sorting;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/*
    If a number has no tens digit, we can assume value to be 0
    If 2 numbers have same tens digit, in that case number with max value will come first
 */
public class TensDigitSorting {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(15, 11, 7, 19);
        func(list);
        System.out.println(list);
    }

    private static void func(List<Integer> list){
        Collections.sort(list, new Comparator<Integer>(){

            @Override
            public int compare(Integer a, Integer b){
                if(tens(a) < tens(b)){
                    return -1;
                } else if(tens(a) == tens(b)){
                    return b - a;
                } else {
                    return 1;
                }
            }
        });
    }

    private static Integer tens(Integer a) {
        if(a < 10){
            return 0;
        } else{
            return (a/10)%10;
        }
    }

}
