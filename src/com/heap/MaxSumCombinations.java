package com.heap;

import java.util.*;

public class MaxSumCombinations {

    class Pair{
        int sum, a, b;
        Pair(int sum, int a, int b) {
            this.sum = sum;
            this.a = a;
            this.b = b;
        }
    }
    public static void main(String[] args) {
        int[] a = {59, 63, 65, 6, 46, 82, 28, 62, 92, 96, 43, 28, 37, 92, 5, 3, 54, 93, 83};
        int[] b = {59, 63, 65, 6, 46, 82, 28, 62, 92, 96, 43, 28, 37, 92, 5, 3, 54, 93, 83};
        int c = 10;

        int ans[] = func(a, b, c);

        System.out.println();
        for(int ele: ans)
            System.out.print(ele + " ");
    }

    private static int[] func(int[] a, int[] b, int c) {
        int n = a.length;
        Arrays.sort(a);
        reverse(a);
        Arrays.sort(b);
        reverse(b);

        List<Integer> list = new ArrayList<>();
        Set<String> set = new HashSet<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>((a1, b1) -> Integer.compare(b1[0], a1[0]));
        pq.add(new int[]{192, 0, 0});
        set.add("0 - 0");
        for(int i = 0; i < c; i++){
            int[] rem = pq.remove();
            list.add(rem[0]);
            int indx1 = rem[1];
            int indx2 = rem[2];

            String s1 = indx1 + "-" + (indx2 + 1);
            String s2 = (indx1 + 1) + "-" + indx2;
            if(!set.contains(s1)){
                pq.add(new int[]{a[indx1] + b[indx2 + 1], indx1, (indx2 + 1)});
            }

            if(!set.contains(s2)){
                pq.add(new int[]{a[indx1 + 1] + b[indx2], (indx1 + 1), indx2});
            }
        }


        return list.stream().mapToInt(i -> i).toArray();
    }

    private static void reverse(int[] arr){
        int n = arr.length;
        int i = 0, j = n - 1;

        while(i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++; j--;
        }
    }
}
