package com.neetcode150.heapsAndPQ;

import java.util.ArrayList;
import java.util.List;

public class PQInternalImpl {
    List<Integer> list;

    public PQInternalImpl() {
        list = new ArrayList<>();
    }

    public void add(int val) {
        list.add(val);
        upHeapify(list.size() - 1);
    }

    private void upHeapify(int i) {
        int immParent = (i - 1) / 2;
        if(list.get(i) < list.get(immParent)) {
            swap(i, immParent);
            upHeapify(immParent);
        }
    }

    public int remove() {
        swap(0, list.size() - 1);
        int rem = list.remove(list.size() -1);
        downHeapify(0);
        return rem;
    }

    private void downHeapify(int i) {
        int min = i;
        int lci = (2*i) + 1;
        if(lci < list.size() && list.get(lci) < list.get(min)) {
            min = lci;
        }

        int rci = (2*i) + 2;
        if(rci < list.size() && list.get(rci) < list.get(min)) {
            min = rci;
        }

        if(min != i) {
            swap(i, min);
            downHeapify(min);
        }
    }

    public int size() {
        return list.size();
    }

    public int peek() {
        return list.get(0);
    }

    public void swap(int i, int j) {
        int temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
}
