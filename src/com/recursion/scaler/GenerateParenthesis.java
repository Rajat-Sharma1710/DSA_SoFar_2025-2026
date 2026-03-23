package com.recursion.scaler;

import java.util.ArrayList;
import java.util.List;

public class GenerateParenthesis {
    public static void main(String[] args) {
         int n = 3;
        List<String> ans = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        func(sb, ans, 0, 0, n);
        System.out.println(ans);
    }

    private static void func(StringBuilder valid, List<String> ans, int open, int closed, int n) {
        if(open == closed && open == n){
            ans.add(valid.toString());
        }

        if(open > n || closed > n){
            return;
        }

        if(open < n){
            valid.append('(');
            func(valid, ans, open + 1, closed, n);
            valid.deleteCharAt(valid.length() - 1);
        }

        if(closed < open) {
            valid.append(')');
            func(valid, ans, open, closed + 1, n);
            valid.deleteCharAt(valid.length() - 1);
        }

        return;
    }
}
