package com.neetcode150.linkedlist;

import java.util.HashMap;
import java.util.Map;

public class LRUCacheImpl {
    public static void main(String[] args) {
        String[] input = {"LRUCache","get","put","get","put","put","get","get"};
        int[][] inputs = {{2},{2},{2,6},{1},{1,5},{1,2},{1},{2}};
        // Initialize LRUCache
        LRUCache lru = new LRUCache(inputs[0][0]);
        System.out.print("null, ");

        for(int i = 1; i < input.length; i++) {
            String str = input[i];
            if(str.equals("put")) {
                lru.put(inputs[i][0], inputs[i][1]);
                System.out.print("null, ");
            } else {
                int val = lru.get(inputs[i][0]);
                System.out.print(val + ", ");
            }
        }
    }
}

class LRUCache {
    Node head, tail;
    Map<Integer, Node> map;
    int size;
    public LRUCache(int capacity) {
        head = new Node(0,0);
        tail = new Node(0,0);
        head.next = tail;
        tail.prev = head;
        map = new HashMap<>();
        size = capacity;
    }

    public int get(int key) {
        if(map.containsKey(key)) {
            Node node = map.get(key);
            remove(node);
            addFirst(node);
            return node.val;
        } else {
            return -1;
        }
    }

    public void put(int key, int value) {
        if(map.containsKey(key)) {
            Node node = map.get(key);
            remove(node);
            // add will insert in map as well
            addFirst(new Node(key, value));
            return;
        }
        if(map.size() >= size) {
            remove(tail.prev);
        }
        addFirst(new Node(key, value));
    }

    private void addFirst(Node node) {
        node.prev = head;
        node.next = head.next;

        head.next = node;
        node.next.prev = node;
        map.put(node.key, node);
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        map.remove(node.key);
    }
}


class Node {
    int key, val;
    Node next, prev;

    public Node(int key, int val) {
        this.key = key;
        this.val = val;
    }
}

