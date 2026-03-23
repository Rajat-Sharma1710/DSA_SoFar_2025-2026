package com.array.sorting;

public class MergeSort {
    public static void main(String[] args) {
        int[] arr = {2, 4, 3, 5, 1};
        mergeSortArr(arr, 0, arr.length - 1);

        for(int ele: arr){
            System.out.print(ele + " ");
        }
        System.out.println();
    }

    private static void mergeSortArr(int[] arr, int start, int end){
        if(start == end){
            return;
        }
        int mid = (end + start) / 2;
        mergeSortArr(arr, start, mid);
        mergeSortArr(arr, mid + 1, end);

        merge(arr, start, mid, end);
    }

    private static void merge(int[] arr, int st, int mid, int end){

        int i = st, j = mid + 1;
        int[] c = new int[mid - st + 1 + end - mid];
        int indx = 0;
        while(i <= mid && j <= end){
            if(arr[i] <= arr[j]){
                c[indx++] = arr[i++];
            } else {
                c[indx++] = arr[j++];
            }
        }

        while(i <= mid){
            c[indx++] = arr[i++];
        }
        while(j <= end){
            c[indx++] = arr[j++];
        }

        /*
            copy the content of C array into the original arr array,
            because st starts from any index we'll store from the st to
            end index in our arr array,

         */

        for(int m = st; m <= end; m++){
            arr[m] = c[m - st];
        }
    }
}
