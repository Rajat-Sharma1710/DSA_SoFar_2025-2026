package com.array.twoPointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QuadrapletSum {
    public static void main(String[] args) {
        int[] arr = {1000000000,1000000000,1000000000,1000000000};
        Arrays.sort(arr);
        List<List<Integer>> ans = func(arr, arr.length, -294967296);
        System.out.println(ans);
    }

    private static List<List<Integer>> func(int[] arr, int n, int target){
        List<List<Integer>> list = new ArrayList<>();
        if(n < 4) return list;

        int i = 0, j = 1;
        int k = j + 1, m = n - 1;

        while(i < n - 3){
            if(i == 0 || (i < n - 3 && arr[i] != arr[i - 1])){
                j = i + 1;
                long sumI = target - arr[i];
                while(j < n - 2){
                    if(j == i + 1 || (j < n - 2 && arr[j] != arr[j - 1])){
                        long sumJ = sumI - arr[j];
                        k = j + 1;
                        m = n - 1;
                        while(k < m){
                            if(arr[k] + arr[m] == sumJ){
                                ArrayList<Integer> list1 = new ArrayList<>();
                                list1.add(arr[k]);
                                list1.add(arr[m]);
                                list1.add(arr[i]);
                                list1.add(arr[j]);
                                list.add(list1);

                                while(k < m && arr[k] == arr[k + 1]) k++;
                                while(m > k && arr[m] == arr[m - 1]) m--;
                                k++;
                                m--;
                            } else if(arr[k] + arr[m] < sumJ){
                                k++;
                            } else {
                                m--;
                            }
                        }
                    }
                    j++;
                }
            }
            i++;
        }
        return list;
    }
}
