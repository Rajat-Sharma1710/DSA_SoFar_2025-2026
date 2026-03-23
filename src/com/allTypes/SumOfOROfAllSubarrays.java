package com.allTypes;

import com.sun.security.jgss.GSSUtil;

import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;

public class SumOfOROfAllSubarrays {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        int ans = bitwiseOr(arr, arr.length);
        System.out.println(ans);
    }

    private static int bitwiseOr(int[] arr, int n) {
        int totalSubarrays = n *(n + 1)/2;
        int ans = 0;
        for(int i = 0; i <= 31; i++){
            // store indexes of nonSet(0) bits
            List<Integer> zeroIndexed = new ArrayList<>();
            for(int j = 0; j < n; j++){
                if(!checkIthBit(arr[j], i)){
                    zeroIndexed.add(j);
                }
            }
            /* cnt of all subarrays where this ith bit is non-set(0)
               which includes continuous and individual zero indexes
             */
            int continuosNonZeroSubarrayCnt = 0;
            int cntZero = 1;  // take 1 because loop starts from 1
            for(int j = 1; j < zeroIndexed.size(); j++){
                if(zeroIndexed.get(j) - zeroIndexed.get(j - 1) == 1){
                    cntZero++;
                } else {
                    continuosNonZeroSubarrayCnt += ((cntZero)*(cntZero + 1)/2);
                    cntZero = 1;
                }
            }
            // to handle last element
            continuosNonZeroSubarrayCnt += ((cntZero) * (cntZero + 1)/2);
            ans += (int) ((totalSubarrays - ((!zeroIndexed.isEmpty()) ? continuosNonZeroSubarrayCnt : 0)) * Math.pow(2, i));
        }
        return ans;
    }

    private static boolean checkIthBit(int num, int i) {
        return (num & (1 << i)) != 0;
    }
}
