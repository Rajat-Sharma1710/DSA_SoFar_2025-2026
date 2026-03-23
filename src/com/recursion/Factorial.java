package com.recursion;

public class Factorial {
    public static void main(String[] args) {
        long ans = factorial(7);
        System.out.println(ans);
    }

    private static long factorial(int n){
        if(n==1){
            return 1L;
        }
        return factorial(n-1) * n;
    }
}
