package com.array.binarySearch;

public class SearchInMatrix {
    public static void main(String[] args) {
        int[][] matrix= {{1}};
        boolean ans = func(matrix, 3);

        System.out.println(ans);
    }

    private static boolean func(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;
        int mid;
        int lo = 0, hi = m - 1;
        int row = 0;
        while(row < n && lo <= hi){
            mid = (lo + hi) / 2;
            if(matrix[row][mid] == target){
                return true;
            } else if(matrix[row][mid] < target){
                if(matrix[row][hi] < target){
                    row++;
                    lo = 0;
                    hi = m - 1;
                } else {
                    lo = mid + 1;
                }
            } else {
                hi = mid - 1;
            }
        }
        return false;
    }
}
