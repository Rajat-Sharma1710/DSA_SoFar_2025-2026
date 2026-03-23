package com.bitManipulation;

public class MinimumStepsToReduceTo1 {
    public static void main(String[] args) {
        int num = 30;
        System.out.println(minSteps(num));
    }

    private static int minSteps(int num){
        if(num == 1){
            return 0;
        }
        if(num % 2 == 0){
            return minSteps(num/2) + 1;
        } else {
            int first = minSteps(num - 1);
            int sec = minSteps(num + 1);

            return Math.min(first, sec) + 1;
        }
    }
}
