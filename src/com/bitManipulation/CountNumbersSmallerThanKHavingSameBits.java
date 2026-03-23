package com.bitManipulation;

public class CountNumbersSmallerThanKHavingSameBits {
    public static void main(String[] args) {
        int k = 45; // 1 0 1 1 0 1
        int countBits = 0;
        int temp = k;
        while(temp > 0){
            int mask = temp & (-temp);
            temp -= mask;
            countBits++;
        }
        int ans = countNumbers(k, 10, countBits);
        System.out.println(ans);
    }

    private static int countNumbers(int k, int pos, int countBits){
        if(pos == 0) return 0;
        if((k & (1 << pos)) == 0){
            return countNumbers(k, pos - 1, countBits);
        } else {
            return countNumbers(k, pos - 1, countBits - 1)
                    + (int)findNCR(pos, countBits);
        }
    }

    private static long findNCR(long n, long r){
        if(n < r) return 0;
        long ans = 1;
        for(int i = 1; i <= r; i++){
            ans *= (n - i + 1);
            ans /= (i);
        }

        return ans;
    }
}
