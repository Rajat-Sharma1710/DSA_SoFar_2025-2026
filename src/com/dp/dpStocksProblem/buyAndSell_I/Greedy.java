package com.dp.dpStocksProblem.buyAndSell_I;

public class Greedy {
    public static void main(String[] args) {
        int[] arr = {7,1, 5, 3, 6, 4};
        int ans = maxProfit(arr, arr.length);
        System.out.println(ans);
    }

    private static int maxProfit(int[] arr, int n){
        int least = Integer.MAX_VALUE;
        int maxPro = Integer.MIN_VALUE;

        for(int ele: arr){
            least = Math.min(least, ele);
            maxPro = Math.max(maxPro, ele - least);
        }

        return maxPro;
    }
}
