package com.bitManipulation;

public class BitsOfNegativeNum {
    public static void main(String[] args) {
        int num = -4;
        findSetBits(num);
    }

    private static void findSetBits(int num){
        for(int i = 0; i <= 31; i++){
            if((num & (1 << i)) > 0){
                System.out.println(i + "th bit is set in " + num);
            }
        }
    }
}
