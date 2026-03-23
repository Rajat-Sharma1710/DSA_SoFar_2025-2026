package com.dp.unboundedKnapsack.rodCutting;
public class Recursion {
    public static void main(String[] args) {
        int[] prices = {3, 5, 8, 9, 10, 17, 17, 20};

        int ans = maxProfit(prices, prices.length, 1);
        System.out.println(ans);
        int ans1 = maxProfit1(prices, prices.length);
        System.out.println(ans1);
    }

    private static int maxProfit(int[] prices, int len, int indxToCut){
        if(len <= 0){
            return 0;
        }
        if(indxToCut == prices.length){
            return prices[indxToCut - 1];
        }
//        System.out.println("Current Call with len " + len + " and indxToCut " + indxToCut);
        if(indxToCut <= len){
            return Math.max(maxProfit(prices, len, indxToCut + 1),
                    prices[indxToCut - 1] + maxProfit(prices, len - indxToCut, indxToCut));
        } else {
            return 0;
        }
    }

    // Good Formula based approach
    private static int maxProfit1(int[] prices, int len){
        if(len == 0){
            return 0;
        }

        int maxAns = Integer.MIN_VALUE;

        for(int i = 1; i <= len; i++){
            maxAns = Math.max(maxAns, prices[i - 1] + maxProfit1(prices, len - i));
        }
        return maxAns;
    }
}
