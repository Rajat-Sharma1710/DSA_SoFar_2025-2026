package com.array;

/* find the Max Profit by finding the difference between
   min buying price and max selling price from the array of stocks
 */
public class BuyAndSellStocks {
    public static void main(String[] args) {
        int[] stocks = {7, 1, 5, 3, 6, 4};
        System.out.println(maxProfit(stocks));
    }

    private static int maxProfit(int[] stocks){
        int n = stocks.length;
        int min = Integer.MAX_VALUE;
        int max = -1;
        for(int i = 0; i < n; i++){
            if(stocks[i] < min){
                min = stocks[i];
            }

            max = Math.max(max, stocks[i] - min);
        }
        return max;
    }
}


