package com.neetcode150.dynamicProgramming.dpOnGrid.variableSourceDest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Triangle {

    public static void main(String[] args) {
        List<List<Integer>> triangle = Arrays.asList(Arrays.asList(-1),
                Arrays.asList(2,3), Arrays.asList(1, -1, -3));
        int min = Integer.MAX_VALUE;
        int n = triangle.size();
        for(int i = 0; i < n; i++) {
            min = Math.min(min, minSum(triangle, n, i, n - 1));
        }
        System.out.println(min);
    }

    private static int minSum(List<List<Integer>> triangle, int n, int indx, int height) {
        if(indx < 0 || indx >= triangle.get(height).size()) return 0;
        if(height == 0) {
            return triangle.get(0).get(0);
        }

        int left = triangle.get(height).get(indx) + minSum(triangle, n, indx - 1, height - 1);
        int right = triangle.get(height).get(indx) + minSum(triangle, n, indx, height - 1);
        return Math.min(left, right);
    }
}
