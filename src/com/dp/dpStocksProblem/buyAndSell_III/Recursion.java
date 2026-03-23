package com.dp.dpStocksProblem.buyAndSell_III;

public class Recursion {
    public static void main(String[] args) {
        int[] prices = {1, 6, 3, 7};
        int ans = maxProfit(prices, 0, true, 0);
        System.out.println(ans);
    }

    private static int maxProfit(int[] prices, int indx, boolean canBuy, int noOfTxns){
        if(noOfTxns == 2 || indx == prices.length){
            return 0;
        }
        if(canBuy){
            return Math.max(-prices[indx] + maxProfit(prices, indx + 1, false, noOfTxns),
                    maxProfit(prices, indx + 1, true, noOfTxns));
        } else {
            return Math.max(prices[indx] + maxProfit(prices, indx + 1, true, noOfTxns + 1)
                    ,maxProfit(prices, indx + 1, false, noOfTxns));
        }
    }
}
