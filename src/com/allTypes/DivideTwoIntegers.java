package com.allTypes;

public class DivideTwoIntegers {
    public static void main(String[] args) {
        int a = -1010369383;
        int b = -2147483648;

        int ans = divide(a, b);
        System.out.println(ans);
    }

    private static int divide(int a, int b){
        if(a == b){
            return 1;
        }
        if(a == Integer.MIN_VALUE && b == -1){
            return Integer.MAX_VALUE;
        }
        if(b == 1){
            return a;
        }
        boolean flag = false;
        int cnt = 0;
        long bigA = a, bigB = b;
        if(a < 0 && a!= Integer.MIN_VALUE){
            bigA = -a;
            cnt++;
        } else if(a == Integer.MIN_VALUE){
            bigA = Integer.MAX_VALUE + 1L;
            cnt++;
        }

        if(b < 0){
            bigB = -b;
            cnt++;
        }
        if(cnt == 1){
            flag = true;
        }
        int ans = 0;
        for(int i = 31; i >= 0; i--){
            long max = bigB * (1L << i);
            if(max <= bigA){
                ans += (1 << i);
                bigA -= max;
            }
        }
        if(flag) return -ans;
        else return ans;
    }
}
