package com.array.sorting;

import java.util.Arrays;

public class reversePairs {
    public static void main(String[] args) {
        int[] arr = {2, 4, 3, 5, 1};
        int ans = reversePairs(arr, arr.length);
        System.out.println(ans);
    }

    private static int reversePairs(int[] arr, int n){
        Arrays.sort(arr);
        int i = 0, j = 1;
        int ans = 0;
        while(true){
            if(j >= n || arr[j]/(2d) > arr[i]){
                break;
            }
            j++;
        }

        ans += (n - j);
        i = 1;
        j = i + 1;
        while(i < n - 1 && j < n){
            while(true){
                if(j >= n || arr[j]/(2d) > arr[i]){
                    break;
                }
                j++;
            }

            ans += (n-j);
            i++;
            j++;
        }
        return ans;
    }
}
