package com.graphs.directed;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SafeStates {
    public static void main(String[] args) {
        int[][] graph = {{1,2},{2,3},{5},{0},{5},{},{}};
        List<Integer> list = eventualSafeNodes(graph);
        System.out.println(list);
    }

    public static List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> res = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        int v = graph.length;
        for(int i = 0; i < v; i++) {
            set.add(i);
        }

        boolean[] vis = new boolean[v];
        boolean[] pathVis = new boolean[v];

        for(int i = 0; i < v; i++) {
            if(!vis[i]) {
                if(cycle(graph, vis, pathVis, i, set)) {
                    for(int j = 0; j < v; j++) {
                        if(pathVis[j]) {
                            set.remove(j);
                        }
                    }
                }
            }
        }

        return new ArrayList<>(set);
    }

    private static boolean cycle(int[][] graph, boolean[] vis, boolean[] pathVis,
                          int i, Set<Integer> set) {
        vis[i] = true;
        pathVis[i] = true;

        for(int node: graph[i]) {
            if(!vis[node]) {
                if(cycle(graph, vis, pathVis, node, set)) return true;
            } else if(pathVis[node]) {
                return true;
            }
        }

        pathVis[i] = false;
        return false;
    }
}
