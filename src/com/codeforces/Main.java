package com.codeforces;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
       String s = "abcde";
       String[] res = solution(s);
       for(String ss: res) System.out.print(ss + " ");
    }

    public static String[] solution(String s) {
        //Write your code here
        int n = s.length();
        String[] list = new String[(n + 1) / 2];
        int indx = 0;
        for(int i = 0; i < n; i += 2) {
            list[indx++] = (s.substring(i, Math.min(i + 2, n)));
        }

        if(n % 2 == 1) {
            list[list.length - 1] += '_';
        }

        return list;
    }
}
