package com.array.sorting;

public class QuickSort {
    public static void main(String[] args) {
        int[] arr = {4, 1, 3, 9, 7};
        quickSort(arr, 0, arr.length - 1);

        for(int ele: arr) {
            System.out.print(ele + " ");
        }
    }

    private static void quickSort(int[] arr, int lo, int hi) {
        if(lo >= hi) {
            return;
        }

        int pIndx = partition(arr, lo, hi);

        quickSort(arr, lo, pIndx - 1);
        quickSort(arr, pIndx + 1, hi);
    }

    private static int partition(int[] arr, int lo, int hi) {
        int pivot = lo;
        while(lo <= hi){
            while(lo <= hi && arr[lo] <= arr[pivot]) lo++;
            while(hi >= lo && arr[hi] >= arr[pivot]) hi--;

            if(lo < hi && arr[lo] > arr[pivot] && arr[hi] < arr[pivot]) {
                int temp = arr[lo];
                arr[lo] = arr[hi];
                arr[hi] = temp;
            }
        }

        int temp = arr[pivot];
        arr[pivot] = arr[lo - 1];
        arr[lo - 1] = temp;
        return lo - 1;
    }
}
