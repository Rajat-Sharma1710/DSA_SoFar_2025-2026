package com.graphs.directed;

import java.util.ArrayList;
import static com.graphs.directed.DirectedGraphsImpl.topo1_cycle;
import static com.graphs.directed.DirectedGraphsImpl.topo1_cycle_1;

public class CycleDetectionInDirected_DFS {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = topo1_cycle_1();
        System.out.println(adj);
        int[] vis = new int[adj.size()];
        boolean isCycle = false;
        for(int i = 0; i < adj.size(); i++){
            if(vis[i] == 0){
                vis[i] = 1;
                if(isCycle(adj, i, vis)) {
                    isCycle = true;
                    break;
                }
            }
        }

        System.out.println(isCycle);
    }

    private static boolean isCycle(ArrayList<ArrayList<Integer>> adj, int vertex, int[] vis) {
        ArrayList<Integer> list = adj.get(vertex);
        if(list.isEmpty()) {
            vis[vertex] = 2;
            return false;
        }
        for(int ele: adj.get(vertex)) {
            if(vis[ele] == 0){
                vis[ele] = 1;
                if(isCycle(adj, ele, vis)){
                    return true;
                }
            } else if(vis[ele] == 1){
                return true;
            }

            vis[ele] = 2;
        }

//        vis[vertex] = 2;
        return false;
    }
}
