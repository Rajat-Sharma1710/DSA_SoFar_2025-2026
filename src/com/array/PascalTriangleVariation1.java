package com.array;

// find the rth row and jth coln indx number in pascal's triangle
public class PascalTriangleVariation1 {
    public static void main(String[] args) {
        int row = 7;
        int col = 4;
        System.out.println(pascal(row, col));
    }

    private static long pascal(int row, int col){
        // equals to finding row - 1 c col - 1 ( ncr )
        long ans = 1;
        for(int i = 1; i < col; i++){
            ans = ans * (row - i);
            ans = ans/i;
        }
        return ans;
    }
}
