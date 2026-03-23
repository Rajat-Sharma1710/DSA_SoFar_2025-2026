package com.samsungCompetencyTest;

import java.util.Scanner;

public class LastYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of test cases -> ");
        int t = sc.nextInt();

        while(t-- > 0) {
            System.out.println("Enter K -> ");
            int k = sc.nextInt();
            int[][] ingre = new int[k][3];

            System.out.println("Enter K number of lines -> ");
            for(int i = 0; i < k; i++) {
                System.out.println(i + " line -> ");
                String[] sArr = sc.nextLine().split(" ");
                int cnt = 0;

                while(cnt < 3) {
                    ingre[i][cnt] = Integer.parseInt(sArr[cnt]);
                    cnt++;
                }
            }

            int[] tar1 = new int[3];
            int[] tar2 = new int[3];
            int[] tar3 = new int[3];

            // Line 1 of target consists of 3 numbers / ingredients
            System.out.println("Enter target line 1 -> ");
            String[] sArr = sc.nextLine().split(" ");
            for(int i = 0; i < 3; i++){
                tar1[i] = Integer.parseInt(sArr[i]);
            }

            // Line 2 of target consists of 3 numbers / ingredients
            System.out.println("Enter target line 2 -> ");
            String[] sArr1 = sc.nextLine().split(" ");
            for(int i = 0; i < 3; i++){
                tar2[i] = Integer.parseInt(sArr1[i]);
            }

            // Line 3 of target consists of 3 numbers / ingredients
            System.out.println("Enter target line 3 -> ");
            String[] sArr2 = sc.nextLine().split(" ");
            for(int i = 0; i < 3; i++){
                tar3[i] = Integer.parseInt(sArr2[i]);
            }

            int totalProtein = 0, totalFat = 0, totalCarbs = 0;
            for(int i = 0; i < ingre.length; i++) {
                totalProtein += ingre[i][0];
                totalFat += ingre[i][1];
                totalCarbs += ingre[i][2];
            }

            int res = ingreToBeAdded(ingre, tar1, totalProtein, totalFat, totalCarbs);
            System.out.println(res);
        }
    }

    private static int ingreToBeAdded(int[][] ingre, int[] tar, int totalProtein,
                                      int totalFat, int totalCarbs) {
        if(tar[0] > totalProtein || tar[1] > totalFat || tar[2] > totalCarbs) {
            return -1;
        }
        return -1;
    }
}
