package com.array.binarySearch;

public class NoOfTimesArrayRotated {
    public static void main(String[] args) {
        int[] arr = {11, 12, 13, 15, 16};
        int ans = findMinInRotatedSorted(arr, arr.length);
        System.out.println(ans);

        int indx = searchInRotatedSorted(arr, arr.length, 16);
        System.out.println(indx);
    }

    private static int findMinInRotatedSorted(int[] a, int len){
        int lo = 0, hi = len - 1;
        int mid;
        while(lo <= hi){
            mid = (lo + hi) / 2;
            if(a[mid] <= a[(mid + 1) % len] && a[mid] <= a[(mid - 1 + len) % len]){
                return a[mid];
            } else if(a[lo] <= a[mid] && a[mid] <= a[hi]){
                hi = mid - 1;
            } else if(a[mid] >= a[lo]){
                lo = mid + 1;
            } else if(a[mid] <= a[hi]){
                hi = mid - 1;
            }
        }
        return -1;
    }

    private static int searchInRotatedSorted(int[] a, int len, int tar){
        int st = 0, end = len - 1;
        int mid;
        while(st <= end){
            mid = (st + end) / 2;
            if(a[mid] == tar){
                return mid;
            } else if(a[st] <= a[mid]){
                if(tar < a[mid]){
                    if(tar < a[st]){
                        st = mid + 1;
                    } else {
                        end = mid - 1;
                    }
                } else{
                    st = mid + 1;
                }
            } else if(a[mid] <= a[end]){
                if(tar > a[mid]){
                    if(tar <= a[end]){
                        st = mid + 1;
                    } else {
                        end = mid - 1;
                    }
                } else {
                    end = mid - 1;
                }
            }
        }
        return -1;
    }
}
