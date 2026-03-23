package com.neetcode150.backtracking;

import java.util.ArrayList;
import java.util.List;

public class GenerateParenthesis {
    public static void main(String[] args) {
        int n = 2;
        List<String> list = new ArrayList<>();
        generateParen(n, 0, 0, new ArrayList<Character>(), list);
        System.out.println(list);
    }

    private static void generateParen(int n, int open, int closed,
                      List<Character> temp, List<String> res) {

        if (temp.size() == n * 2) {
            StringBuilder sb = new StringBuilder();
            for (Character ch : temp) sb.append(ch);
            res.add(sb.toString());
            return;
        }

        if (open < n) {
            temp.add('(');
            generateParen(n, open + 1, closed, temp, res);
            temp.remove(temp.size() - 1);
        }
        if (closed < n) {
            temp.add(')');
            generateParen(n, open, closed + 1, temp, res);
            temp.remove(temp.size() - 1);
        }
    }
}
