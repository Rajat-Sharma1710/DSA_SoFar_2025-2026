package com.neetcode150.stacksAndQueues;

import java.util.Stack;

public class CheckSimilarExpression {
    public static void main(String[] args) {
        String a = "a-(b-(c+d))";
        String b = "a-b+c+d";

        char[] arr1 = new char[26];
        char[] arr2 = new char[26];

        evaluate(a, arr1);
        evaluate(b, arr2);

        boolean flag = true;
        for(int i = 0; i < 26; i++) {
//            System.out.println(arr1[i] + " " + arr2[i]);
            if(arr1[i] != arr2[i]) {
                flag = false;
                break;
            }
        }

        System.out.println(flag);
    }

    private static void evaluate(String a, char[] arr) {
        int len = a.length();
        Stack<Character> st = new Stack<>();
        char current_sign = '+';
        st.push('+');

        for(int i = 0; i < len; i++) {
            char ch = a.charAt(i);
            // chars
            if(ch >= 'a' && ch <= 'z') {
                if(st.peek() != current_sign) {
                    arr[ch - 'a'] = '-';
                } else {
                    arr[ch - 'a'] = '+';
                }
            } else if(ch == '+' || ch == '-') {
                current_sign = ch;
            } else {
                if(ch == ')') {
                    st.pop();
                } else {
                    if(st.peek() != current_sign) {
                        st.push('-');
                    } else {
                        st.push('+');
                    }
                    current_sign = '+';
                }
            }
        }
    }
}
