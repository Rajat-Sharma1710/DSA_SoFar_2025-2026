package com.dp.dpStocksProblem.buyAndSell_II;

public class Greedy {
    public static void main(String[] args) {
        int[] arr = {7, 1, 5, 6, 3, 6, 4};
        int ans = maxProfit(arr, arr.length);
        System.out.println(ans);
    }

    private static int maxProfit(int[] prices, int n) {
        int i = 0, j = 0;
        int maxProfit = 0;
        while(i < n - 1){
            while(j < n - 1 && prices[j] > prices[j + 1]){
                i++; j++;
            }
            i = j;
            while(j < n - 1 && prices[j] <= prices[j + 1]){
                j++;
            }
            maxProfit += (prices[j] - prices[i]);
            i = j;
        }
        return maxProfit;
    }
}
