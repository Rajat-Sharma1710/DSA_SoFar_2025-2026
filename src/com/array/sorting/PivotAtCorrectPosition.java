package com.array.sorting;

public class PivotAtCorrectPosition {
    public static void main(String[] args) {
        int[] arr = {10, 3, 8, 15 ,6, 12, 2, 18, 7, 15, 14};
        int[] arr1 = {10, 9};
        pivotPosition(arr, arr.length, 3, 7, 2);
        for(int ele: arr){
            System.out.print(ele + " ");
        }
    }

    private static void pivotPosition(int[] arr, int len, int i, int j, int pivotIndx){
//        int i = 1, j = len - 1;
        while(i <= j){
            if(arr[i] < arr[pivotIndx]){
                i++;
            } else {
                while(j >= i && arr[j] > arr[pivotIndx]){
                    j--;
                }
                if(j >= i){
                    swap(arr, i, j);
                    i++; j--;
                }
            }
        }
        swap(arr, pivotIndx, i - 1);
    }

    private static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
