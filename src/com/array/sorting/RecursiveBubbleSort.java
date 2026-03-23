package com.array.sorting;

public class RecursiveBubbleSort {
    public static void main(String[] args) {
        int[] arr = {6, 5, 4, 3, 2};
        bubbleSortRecursive(arr, arr.length - 1);
        for(int ele: arr){
            System.out.print(ele + " ");
        }
    }

    private static void bubbleSort(int[] arr) {
        int n = arr.length;
        for(int i = n - 1; i > 0; i--) {
            for(int j = 0; j < i; j++) {
                if(arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1]  = temp;
                }
            }
        }
    }

    private static void bubbleSortRecursive(int[] arr, int n) {
        if(n == 0) return;
        for(int j = 0; j < n; j++) {
            if(arr[j] > arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1]  = temp;
            }
        }

        bubbleSortRecursive(arr, n - 1);
    }
}
