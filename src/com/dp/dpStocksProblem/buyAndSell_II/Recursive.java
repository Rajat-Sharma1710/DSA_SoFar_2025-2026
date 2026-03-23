package com.dp.dpStocksProblem.buyAndSell_II;

public class Recursive {
    public static void main(String[] args) {
        int[] arr = {7, 1, 5, 3, 6, 4};
        // true here is can buy, false is cannot buyl
        int res = maxProfit(arr, 0, true);
        System.out.println(res);
    }

    private static int maxProfit(int[] prices, int indx, boolean canBuy){
        if(indx == prices.length){
            return 0;
        }
        if(canBuy){
            return Math.max(-prices[indx] + maxProfit(prices, indx + 1, false)
            , maxProfit(prices, indx + 1, true));
        } else {
            return Math.max(prices[indx] + maxProfit(prices, indx + 1, true)
            , maxProfit(prices, indx + 1, false));
        }
    }
}
