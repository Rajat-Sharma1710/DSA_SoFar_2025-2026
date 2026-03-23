package com.leetcode;

public class Leetcode_1769 {
    public static void main(String[] args) {
        String boxes = "001011";
        int[] ans = minOperations(boxes);
        display(ans);
    }

    private static int[] minOperations(String boxes){
        int n = boxes.length();
        int[] arr = new int[n];

        int[] preLeft = new int[n];
        int cntBalls = 0;
        preLeft[0] = 0;
        if(boxes.charAt(0) == '1') cntBalls++;
        for(int i = 1; i < n; i++){
            preLeft[i] = cntBalls + preLeft[i - 1];
            if(boxes.charAt(i) == '1') cntBalls++;
        }

        cntBalls = 0;
        int[] preRight = new int[n];
        preRight[n - 1] = 0;
        if(boxes.charAt(n - 1) == '1') cntBalls++;
        for(int i = n - 2; i >= 0; i--){
            preRight[i] = cntBalls + preRight[i + 1];
            if(boxes.charAt(i) == '1') cntBalls++;
        }

        for(int i = 0; i < n; i++){
            arr[i] = preLeft[i] + preRight[i];
        }
        return arr;
    }

    private static void display(int[] arr){
        for(int ele: arr){
            System.out.print(ele + " ");
        }
    }
}
