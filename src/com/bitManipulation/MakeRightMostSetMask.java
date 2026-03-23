package com.bitManipulation;

public class MakeRightMostSetMask {
    public static void main(String[] args) {
        int num = 76; // 1 0 0 1 1 0 0 (binary)
        int ans = rightMostSetBitMask(num);
        System.out.println(ans);
    }

    private static int rightMostSetBitMask(int num){
//        int x = 0;
//        while(x < num && (num & (1 << x)) == 0){
//            x++;
//        }
//        return (1 << x);


        /*
            Right Most Set bit is equals to (num & 2's complement of num)
            return num & (-num)
         */

        return num & (-num);
    }
}
