package com.bitManipulation;

public class CommonOperations {
    public static void main(String[] args) {
        int n = 13;
        int res = toggleSetBit(n, 2);
        System.out.println(res);
    }

    private static int toggleSetBit(int n, int i) {
        return (n ^ (1 << i));
    }

    private static int clearIthBit(int n, int i) {
        return (n & ~(1 << i));
    }
}
