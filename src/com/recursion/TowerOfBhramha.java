package com.recursion;

public class TowerOfBhramha {
    static long ans;
    public static void main(String[] args) {
        int n = 3;
        int s = 1, d = 3, h = 2;
        ans = 0;
        func(n, s, d, h);
        System.out.println(ans);
    }

    private static void func(int n, int s, int d, int h){
//        if(n == 1){
//            System.out.println("move disk " + n + " from rod " + s + " to rod " + d);
//            return 1;
//        }
//
//        ans+= func(n-1, s, h, d);
//        ans+= 1;
//        System.out.println("move disk " + n + " from rod " + s + " to rod " + d);
//        ans+= func(n-1, h, d, s);
//        return ans;

        if(n>0){
            func(n-1, s, h, d);
            ans++;
            func(n-1, h, d, s);
        }
    }
}
