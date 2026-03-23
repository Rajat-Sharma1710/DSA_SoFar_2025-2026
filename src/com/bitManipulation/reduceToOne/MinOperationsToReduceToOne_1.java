package com.bitManipulation.reduceToOne;

/*
    Operations :
        1. decrement by 1
        2. increment by 1
        3. If n is a multiple of 3, divide it by 3
 */
public class MinOperationsToReduceToOne_1 {
    public static void main(String[] args) {
        int num = 21;
        int ans = minOperations(num);
        System.out.println(ans);
    }

    private static int minOperations(int n){
        if(n == 2){
            return 1;
        }
        int cnt = 0;
        while(n != 1){
            cnt++;
            if(n % 3 == 0){
                n /= 3;
            } else if(n % 3 == 1){
                n -= 1;
            } else if(n % 3 == 2){
                n += 1;
            }
        }
        return cnt;
    }
}
