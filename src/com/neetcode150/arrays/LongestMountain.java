package com.neetcode150.arrays;

public class LongestMountain {
    public static void main(String[] args) {
        int[] arr = {1,1,0,0,1,0};
        System.out.println(longestMountain(arr));
    }

    public static int longestMountain(int[] arr) {
        int n = arr.length;
        if(n == 1 || n == 2) return 0;

        int len = 0;
        int firstRM = -1;
        int secondRM = -1;
        int mountain = -1;
        for(int i = 0; i < n; i++) {
            if(i > 0 && i < n - 1) {
                if(arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {
                    mountain = i;
                }
            }
            if(isReverseMountain(arr, i)) {
                if(firstRM == -1) {
                    firstRM = i;
                } else if(secondRM == -1) {
                    secondRM = i;
                    if(mountain > firstRM && mountain < secondRM) {
                        len = Math.max(len, secondRM - firstRM + 1);
                    }
                } else {
                    firstRM = secondRM;
                    secondRM = i;
                    if(mountain > firstRM && mountain < secondRM) {
                        len = Math.max(len, secondRM - firstRM + 1);
                    }
                }
            }
        }

        if(firstRM != -1 && secondRM != -1 && mountain > firstRM && mountain < secondRM) {
            len = Math.max(len, secondRM - firstRM + 1);
        }
        return len;
    }

    private static boolean isReverseMountain(int[] arr, int i) {
        if(i == 0) {
            return arr[0] < arr[1];
        }
        if(i == arr.length - 1) {
            return arr[i] < arr[i - 1];
        }

        return arr[i] <= arr[i - 1] && arr[i] <= arr[i + 1];
    }
}
