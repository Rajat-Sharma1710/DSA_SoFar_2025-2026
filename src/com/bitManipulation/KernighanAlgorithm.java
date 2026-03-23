package com.bitManipulation;

/*
find the number of Set bits in the given num
 */
public class KernighanAlgorithm {
    public static void main(String[] args) {
        int num = 115; // 1 1 1 0 0 1 1 (binary)
        System.out.println(setBits(num));
    }
    private static int setBits(int x){
        int cnt = 0;
        while(x > 0){
            int rsbMask = x & (-x);
            x -= rsbMask;
            cnt++;
        }
        return cnt;
    }
}
