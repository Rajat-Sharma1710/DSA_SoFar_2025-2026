package com.recursion;

public class Demo {
    static int max = 0;
    public static void main(String[] args) {
        String s =  resultingString("bcda");
        System.out.println(s);
    }
    public static String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s);
        int n = sb.length();
        String res = sb.toString();

        for(int i = 0; i < n - 1; i++) {
            if((sb.charAt(i) - 'a' == (sb.charAt(i + 1) - 'a' + 1) % 26) ||
                    ((sb.charAt(i) - 'a' + 1) % 26 == sb.charAt(i + 1) -'a')) {
                sb.delete(i, i + 2);
                String small = resultingString(sb.toString());
                if(small.compareTo(res) < 0) {
                    res = small;
                }
            }
        }

        return res;
    }
}
