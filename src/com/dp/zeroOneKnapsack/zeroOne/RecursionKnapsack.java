package com.dp.zeroOneKnapsack.zeroOne;

/*
    Maximum profit returned after putting items in bag
    with max value and given capacity of bag
 */
public class RecursionKnapsack {
    public static void main(String[] args) {
        int[] wei = {1, 3, 4, 5};
        int[] val = {1, 4, 5, 7};

        System.out.println(knapsack(wei, val, 7, val.length - 1));
    }

    private static int knapsack(int[] we, int[] val , int w, int n){
        if(w == 0 || n < 0){
            return 0;
        }
        if(we[n] <= w){
            return Math.max(val[n] + knapsack(we, val, w - we[n], n - 1)
                    , knapsack(we, val, w, n - 1));
        } else {
            return knapsack(we, val, w, n - 1);
        }
    }

}
