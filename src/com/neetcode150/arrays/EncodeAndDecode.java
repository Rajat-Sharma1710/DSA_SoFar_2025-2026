package com.neetcode150.arrays;

public class EncodeAndDecode {
    public static void main(String[] args) {
        String[] arr = {"43975R@1", "235!!@#gsjl", "45"};
        Solution obj = new Solution();
        String s = obj.encode(arr);
        String[] res = obj.decode(s);

        for(String ss: res) {
            System.out.print(ss + " ");
        }
    }
}

class Solution {
    int size;
    public String encode(String s[]) {
        // write your logic to encode the strings
        size = s.length;
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < size; i++) {
            sb.append(s[i].length());
            sb.append("$");
            for(char ch: s[i].toCharArray()) {
                sb.append(ch);
            }
        }

        return sb.toString();
    }

    public String[] decode(String s) {
        // write your logic to decode the string
        String[] res = new String[size];
        int cnt = 0;
        int i = 0;
        while(i < s.length()) {
            int j = i;
            while(j < s.length() && s.charAt(j) != '$') j++;

            int num = Integer.parseInt(s.substring(i, j));
            i = j + 1;
            res[cnt++] = s.substring(i, i + num);
            i = i + num;
        }

        return res;
    }
}
