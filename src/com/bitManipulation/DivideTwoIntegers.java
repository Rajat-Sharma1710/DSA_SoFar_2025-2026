package com.bitManipulation;

public class DivideTwoIntegers {
    /*
        (1 << 31) is considers it as int hence ends in overflow
        use (1L << 31)
     */
    public static void main(String[] args) {
        int dividend = -2147483648, divisor = -1;
        int ans = divideWithoutOperators(dividend, divisor);
        System.out.println(ans);
    }

    private static int divide(int dividend_, int divisor_){
        long ans = 0;
        if(dividend_ == divisor_) return 1;

        boolean negate = false;
        if((dividend_ < 0 && divisor_ > 0) || (dividend_ > 0 && divisor_ < 0)){
            negate = true;
        }

        long dividend = (dividend_ < 0) ? -(dividend_ * 1L) : (dividend_ * 1L);
        long divisor = (divisor_ < 0) ? -(divisor_*1L) : (divisor_ * 1L);

        while(dividend >= divisor){
            int cnt = 1;
            long temp = divisor;
            while(dividend > (temp)){
                temp = temp << cnt;
                cnt++;
            }

            dividend -= (divisor << --cnt);
            ans += (1L << cnt);
        }
        if(ans == (1L << 31)) return Integer.MAX_VALUE;
        return (negate) ? (int)-ans : (int)ans;
    }

    private static int divideWithoutOperators(int a, int b) {
        if(a == b) return 1;
        boolean negative = false;
        if((a < 0 && b >= 0) || (b < 0 && a >= 0)) negative = true;
        long dividend = Math.abs((long)a);
        long divisor = Math.abs((long)b);
        int cnt = 0;
        long ans = 0;
        while(divisor <= dividend){
            cnt = 0;
            while((divisor << (cnt + 1)) <= dividend){
                cnt++;
            }
            ans = (ans + (1L << cnt));
            dividend -= (divisor << cnt);
        }
        if(ans == (1L << 31) && negative) {
            return Integer.MAX_VALUE;
        }
        return (negative) ? (int)(ans * -1) : (int)ans;
    }
}
