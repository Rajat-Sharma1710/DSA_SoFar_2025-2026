package com.neetcode150.heapsAndPQ;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        PQInternalImpl pq = new PQInternalImpl();
        pq.add(5);
        pq.add(10);
        pq.add(15);
        pq.add(7);
        System.out.println(pq.peek());
        System.out.println(pq.remove());
        pq.add(18);
        System.out.println(pq.peek());
        System.out.println(pq.remove());
        System.out.println(pq.peek());
    }
}
