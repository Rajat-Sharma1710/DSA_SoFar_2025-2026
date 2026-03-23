package com.bitManipulation.reduceToOne;

/*
    Operations
        1. If n is odd do n/2
        2. if n is even do n - 1 or n + 1
 */
public class MinOperationsToReduceToOne_2 {
    public static void main(String[] args) {
        int num = 15;
        int ans = minOperations_2(num);
        System.out.println(ans);
    }

    private static int minOperations_2(int num){
        int cnt = 0;
        while(num != 1){
            cnt++;
            if(num == 3){
                num -= 1;
            }
            else if(num % 2 == 0){
                num >>= 1;
            } else if(num % 4 == 1){
                num -= 1;
            } else if(num % 4 == 3){
                num += 1;
            }
        }
        return cnt;
    }
}
