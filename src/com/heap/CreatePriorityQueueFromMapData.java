package com.heap;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class CreatePriorityQueueFromMapData {
    public static void main(String[] args) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(2, 4);
        map.put(0, 2);
        map.put(1, 3);
        map.put(3, 2);
        map.put(4, 1);
        System.out.println(map);

        PriorityQueue<Integer> pq = new PriorityQueue<>(
                (a, b) -> map.get(b) - map.get(a)
        );
        pq.addAll(map.keySet());
        while(!pq.isEmpty()){
            System.out.println(pq.remove());
        }
    }
}
