package com.array.slidingWindow;

public class CountAnagrams {
    private static final int maxSize = 26;

    public static void main(String[] args) {
        String pat = "for";
        String txt = "forxxorfxdofr";

        int ans = search(pat, txt);
        System.out.println(ans);
    }
    private static int search(String pat, String txt) {
        // code here
        int[] patArr = new int[maxSize];
        int[] txtArr = new int[maxSize];

        int m = pat.length();
        int n = txt.length();

        for(int i = 0; i < m; i++){
            patArr[pat.charAt(i) - 'a']++;
            txtArr[txt.charAt(i) - 'a']++;
        }
        int cnt = 0;
        for(int i = m; i < n; i++){
            // check both the arrays are same or not
            if(isSame(patArr, txtArr)){
                cnt++;
            }

            // remove last from txt and add next
            txtArr[txt.charAt(i - m) - 'a']--;
            txtArr[txt.charAt(i) - 'a']++;
        }

        if(isSame(patArr, txtArr)){
            cnt++;
        }

        return cnt;
    }

    private static boolean isSame(int[] arr1, int[] arr2){
        int n = arr1.length;
        int m = arr2.length;
        if(n != m){
            return false;
        }
        for(int i = 0; i < n; i++){
            if(arr1[i] != arr2[i]) return false;
        }
        return true;
    }
}
