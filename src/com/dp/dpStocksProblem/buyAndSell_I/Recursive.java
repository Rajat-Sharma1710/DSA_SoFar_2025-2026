package com.dp.dpStocksProblem.buyAndSell_I;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

public class Recursive {
    public static void main(String[] args) {
        int[] arr = {7,1, 5, 3, 6, 4};
        int ans = maxProfit(arr, 0, false);
        System.out.println(ans);
    }

    private static int maxProfit(int[] arr, int indx, boolean canSell) {
        if(indx == arr.length){
            return 0;
        }

        if(!canSell){
            return Math.max(-arr[indx] + maxProfit(arr, indx + 1, true),
                    maxProfit(arr, indx + 1, false));
        } else {
            return Math.max(arr[indx], maxProfit(arr, indx + 1, true));
        }
    }
}
