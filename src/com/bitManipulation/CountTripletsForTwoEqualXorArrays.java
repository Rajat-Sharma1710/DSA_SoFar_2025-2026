package com.bitManipulation;

public class CountTripletsForTwoEqualXorArrays {
    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 6, 7};
        int ans = countTriplets(arr, arr.length);
        System.out.println(ans);
    }

    private static int countTriplets(int[] arr, int n){
        int xor1 = 0;
        int xor2 = 0;
        int cnt = 0;
        for(int i = 0; i < n - 1; i++){
            for(int j = i + 1; j < n; j++){
                xor1 ^= arr[j - 1];
                xor2 = 0;
                for(int k = j; k < n; k++){
                    xor2 ^= arr[k];
                    if(xor1 == xor2) cnt++;
                }
            }
        }
        return cnt;
    }
}
