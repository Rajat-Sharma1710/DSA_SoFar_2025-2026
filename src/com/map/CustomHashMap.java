package com.map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

public class CustomHashMap<K,V> {
    class Node {
        K key;
        V value;
        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
    int size;
    LinkedList<Node>[] buckets;

    public CustomHashMap() {
        buckets = new LinkedList[4];
        size = 4;
        for(int i = 0; i < 4; i++){
            buckets[i] = new LinkedList<>();
        }
    }

    public void put(K key, V value) {
        int indx = hashFunc(key);
        int keyIndx = getIndxWithInBucket(key, indx);
        if(keyIndx == -1){
           Node newNode = new Node(key, value);
           buckets[indx].add(newNode);
        } else {
            Node node = buckets[indx].get(keyIndx);
            node.value = value;
        }
    }

    public V getKey(K key) {
        int indx = hashFunc(key);
        int keyIndx = getIndxWithInBucket(key, indx);
        if(keyIndx == -1){
            return null;
        } else {
            Node node = buckets[indx].get(keyIndx);
            return node.value;
        }
    }

    public boolean contains(K key) {
        int indx = hashFunc(key);
        int keyIndx = getIndxWithInBucket(key, indx);
        if(keyIndx == -1){
            return false;
        } else {
            return true;
        }
    }

    public K remove(K key) {
        int indx = hashFunc(key);
        int keyIndx = getIndxWithInBucket(key, indx);
        if(keyIndx == -1){
            return null;
        } else {
            Node node = buckets[indx].remove(keyIndx);
            size--;
            return node.key;
        }
    }

    public List<K> keySet() {
        List<K> list = new ArrayList<>();
        for(LinkedList<Node> ll: buckets) {
            for(Node node: ll){
                list.add(node.key);
            }
        }
        return list;
    }

    public int hashFunc(K key){
        int hashCode = key.hashCode();
        return Math.abs(hashCode) % size;
    }

    public int getIndxWithInBucket(K key, int indx){
        int keyIndx = 0;
        for(Node node: buckets[indx]){
            if(node.key.equals(key)){
                return keyIndx;
            }
            keyIndx++;
        }
        return -1;
    }

    public void printMap() {
        for(LinkedList<Node> ll: this.buckets) {
            for(Node node: ll){
                System.out.print("[");
                System.out.print(node.key + " , " + node.value);
                System.out.print("] ");
//                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        CustomHashMap<String, Integer> map = new CustomHashMap<>();
        map.put("India", 2);
        map.put("Saurashtra", 4);
        map.put("China", 45);
        map.put("USA", 5);

        map.printMap();

        String rem = map.remove("Saurahtra");
        System.out.println(rem);

        map.printMap();
    }
}
