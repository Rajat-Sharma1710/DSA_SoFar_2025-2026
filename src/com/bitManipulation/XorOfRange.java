package com.bitManipulation;

public class XorOfRange {
    public static void main(String[] args) {
        int l = 4, r = 8;
        int res = findXor(l, r);
        System.out.println(res);
    }

    private static int findXor(int l, int r) {
        return findXorRange(r) ^ findXorRange(l) ^ l;
    }

    private static int findXorRange(int r) {
        if(r % 4 == 0) {
            return r;
        } else if(r % 4 == 1) {
            return 1;
        } else if(r % 4 == 2) {
            return r + 1;
        } else {
            return 0;
        }
    }
}
