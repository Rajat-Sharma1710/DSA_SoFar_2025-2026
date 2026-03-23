package com.neetcode150.stacksAndQueues;

public class ValidParenthesis {
    public static void main(String[] args) {
        String s = "}}{{";
        System.out.println(isValid(s));

    }

    private static boolean isValid(String s) {
        int n = s.length();
        int[] arr = new int[3];

        for(char ch: s.toCharArray()) {
            switch(ch) {
                case '(':
                    arr[0]++;
                    break;
                case ')':
                    arr[0]--;
                    break;
                case '{':
                    arr[1]++;
                    break;
                case '}':
                    arr[1]--;
                    break;
                case '[':
                    arr[2]++;
                    break;
                case ']':
                    arr[2]--;
                    break;
                default:
                    break;
            }
        }
        int res = 0;
        for(int ele: arr) res += ele;
        return res == 0;
    }
}
