package com.neetcode150.arrays;

public class BuyAndSellStocks_II {
    public static void main(String[] args) {
        int[] prices = {1, 2, 3, 4, 5};
        int profit = maxProfit(prices);
        System.out.println(profit);
    }

    public static int maxProfit(int[] prices) {
        int n = prices.length;

        int buy = prices[0];
        int sell = prices[0];
        int profit = 0;

        int res = 0;
        for(int i = 1; i < n; i++) {
            if(prices[i] > sell) {
                sell = prices[i];
                profit = Math.max(profit, sell - buy);
            } else {
                res += profit;
                buy = prices[i];
                sell = prices[i];
                profit = 0;
            }
        }

        return res + profit;
    }
}
