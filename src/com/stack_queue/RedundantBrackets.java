package com.stack_queue;

public class RedundantBrackets {
    public static void main(String[] args) {
        String s = "(a-(c)-d*((c)))";
        boolean res = checkRedundancy(s);
        System.out.println(res);
    }

    public static boolean checkRedundancy(String s) {
        // code here
        int n = s.length();
        int lo = 0, hi = n - 1;

        int diff = Integer.MAX_VALUE;
        while(lo < hi) {
            if(s.charAt(lo) == '(' && s.charAt(hi) == ')') {
                if(diff == Integer.MAX_VALUE) {
                    diff = hi - lo;
                } else {
                    int currDiff = hi - lo;
                    if( currDiff == 2 || Math.abs(currDiff - diff) == 2) return true;
                    else diff = currDiff;
                }
                lo++; hi--;
            } else if(s.charAt(lo) != '(') {
                lo++;
            } else {
                hi--;
            }
        }

        return false;
    }
}
