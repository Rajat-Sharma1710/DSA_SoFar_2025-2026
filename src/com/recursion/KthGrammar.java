package com.recursion;

public class KthGrammar {
    public static void main(String[] args) {
        int n = 5;
        int k = 7;
        System.out.println(func(n, k));
    }

    private static int func(int n, int k){
        if(n == 1 && k == 1){
            return 0;
        }
        double mid = Math.pow(2, n-1)/2;

        if(k<=mid){
            return func(n-1, k);
        } else {
            return ~func(n-1, (int) (k-mid));
        }
    }
}
