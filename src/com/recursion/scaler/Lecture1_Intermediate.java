package com.recursion.scaler;

public class Lecture1_Intermediate {
    static int mod = 1000000007;
    public static void main(String[] args) {
        /*

         */
//        System.out.println(func(5, 6));
//        System.out.println(func(9, 9));

        int ans = fasterFunc(10000, 100);
        long ans2 = func(10000, 100);
        System.out.println(ans);
        System.out.println(ans2);
    }

    /*
        Simple way to find out power(a, n) with log(n) TC
     */
    private static int func(int a, int n) {
        if (n == 1) return a;
        int ans = (func(a, n / 2) % mod);
        if (n % 2 == 0) {
            return ((ans % mod) * (ans % mod)) % mod;
        } else {
            return a * (ans % mod) * ans;
        }
    }

    /*
        We need to tackle Overflow exception in this and also return the answer
        in integer.
        MOD = 1000000007
        To be implemented
     */
    private static int fasterFunc(int a, int n) {
        if(n == 0) return 1;
        long temp = fasterFunc(a, n / 2);
        temp = (temp * temp) % mod; // We took temp in long so, it won't exceed
        if(n % 2 == 0) {
            return (int)temp;
        } else {
            return (int) ((a * temp) % mod);
        }
    }
}
