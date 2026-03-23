package com.dp.unboundedKnapsack.coinChange_II;

/*
    Min number of coins to make given sum
 */
public class Recursion {
    static int min;
    public static void main(String[] args) {
        int[] coins = {1, 2, 3};
        int ans = minCoins(coins, 5, 2);
        System.out.println(ans);
    }

    private static int minCoins(int[] coins, int givenSum, int indx) {
        if(indx == 0){
            if(givenSum % coins[indx] == 0) return givenSum / coins[indx];
            else return Integer.MAX_VALUE - 1;
        }

        if(givenSum < 0){
            return 0;
        }

        return Math.min(minCoins(coins, givenSum, indx - 1)
                ,(1 + minCoins(coins, givenSum - coins[indx], indx)));
    }
}
