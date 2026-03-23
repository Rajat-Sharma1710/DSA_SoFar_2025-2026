package com.greedy;

import java.util.*;

public class GreedyQ2 {
    public static void main(String[] args) {
        int A[] = {5, 5, 3, 3, 1, 5, 3, 5};
        int B[] = {4, 8, 7, 1, 5, 3, 2, 6};

        long ans = func(A, B);
        System.out.println(ans);
    }

    private static long func(int[] A, int[] B) {
        int n = A.length;
        List<Pair> list = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            list.add(new Pair(A[i], B[i]));
        }

        Collections.sort(list, new PairComparator());

        PriorityQueue<Pair> pq = new PriorityQueue<>(new Comparator<Pair>() {
            @Override
            public int compare(Pair p1, Pair p2) {
                return (int) (p1.pro - p2.pro);
            }
        });
        int time = 0;
        int i = 0;
        while(i < n){
            Pair p = list.get(i);
            if(time < p.exp){
                pq.add(p);
                time++;
                i++;
            } else if(time == p.exp) {
                Pair top = pq.peek();
                if(top.pro < p.pro){
                    pq.poll();
                    time--;
                    pq.add(p);
                    time++;
                }
                i++;
            }
        }
        long maxPro = 0;
        while(!pq.isEmpty()) {
            maxPro += pq.poll().pro;
        }
        return maxPro;
    }
}

class Pair {
    int exp;
    long pro;
    public Pair(int exp, long pro) {
        this.exp = exp;
        this.pro = pro;
    }
}

class PairComparator implements Comparator<Pair> {
    @Override
    public int compare(Pair p1, Pair p2) {
        if(p1.exp == p2.exp) {
            return (int) (p2.pro - p1.pro);
        }
        return p1.exp - p2.exp;
    }
}
