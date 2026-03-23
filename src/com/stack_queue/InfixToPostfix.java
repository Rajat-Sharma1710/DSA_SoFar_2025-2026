package com.stack_queue;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class InfixToPostfix {
    public static void main(String[] args) {
        String s = "h^m^q^(7-4)";
        System.out.println(infixToPostfix(s));
    }

    public static String infixToPostfix(String s) {
        // code here
        Map<Character, Integer> map = new HashMap<>();
        map.put('^', 4);
        map.put('/', 3);
        map.put('*', 3);
        map.put('+', 2);
        map.put('-', 2);

        Stack<String> operand = new Stack<>();
        Stack<Character> operator = new Stack<>();

        int n = s.length();
        for(int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if(ch == '(') {
                operator.push(ch);
            } else if(ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '^') {
                while(!operator.isEmpty() && operator.peek() != '(' && map.get(operator.peek()) >= map.get(ch)) {
                    String p1 = operand.pop();
                    String p2 = operand.pop();
                    char rem = operator.pop();

                    operand.push(p2 + p1 + rem);
                }
                operator.push(ch);
            } else if(ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z') {
                operand.push(ch+"");
            } else {
                while(!operator.isEmpty() && operator.peek() != '(') {
                    String p1 = operand.pop();
                    String p2 = operand.pop();
                    char rem = operator.pop();

                    operand.push(p2 + p1 + rem);
                }
                operator.pop();
            }
        }

        while(!operator.isEmpty()) {
            String p1 = operand.pop();
            String p2 = operand.pop();
            char rem = operator.pop();

            operand.push(p2 + p1 + rem);
        }

        return operand.pop();
    }
}
