package com.neetcode150.backtracking;

import java.util.ArrayList;
import java.util.List;

public class LetterCombinations {
    public static void main(String[] args) {
        String digits = "237";
        String[] arr = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs",
                "tuv", "wxyz"};

        List<String> res = new ArrayList<>();
        combinations(digits, arr, res, 0, new StringBuilder());
        System.out.println(res);
    }

    private static void combinations(String digits, String[] arr, List<String> res,
                      int indx, StringBuilder sb) {
        if(indx == digits.length()) {
            res.add(new String(sb));
            return;
        }

        /*
            for every number in the digits, it has the option to take all
            the character present in it.
            eg. for digits = "237" and index = 2, the character is 7,
            so arr[7] = "pqrs" 7 has 4 options and it will take each char
            one by one to make different combinations.
        */
        char ch = digits.charAt(indx);
        String s = arr[ch - '0'];
        for(int i = 0; i < s.length(); i++) {

            sb.append(s.charAt(i));
            combinations(digits, arr, res, indx + 1, sb);

            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
