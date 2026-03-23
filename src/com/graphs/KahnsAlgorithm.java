package com.graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

import static com.graphs.directed.DirectedGraphsImpl.*;

// We actually don't need vis array here, Just call sequence 1 time, it'll cover all vertices
// Think about this....
public class KahnsAlgorithm {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = topo3();
//        System.out.println(adj);

        int[] inOrder = new int[adj.size()];
        for(int i = 0; i < adj.size(); i++){
            for(int ele: adj.get(i)){
                inOrder[ele]++;
            }
        }

        int[] ans = new int[adj.size()];
        funcLL(adj.size(), adj, inOrder, ans);


        for(int ele: ans) System.out.print(ele + " ");
    }

    private static void sequence(ArrayList<ArrayList<Integer>> adj, int vertex, int[] inOrder, ArrayList<Integer> topo,
    boolean[] vis) {

        Queue<Integer> que = new LinkedList<>();
        for(int i = 0; i < inOrder.length; i++){
            if(inOrder[i] == 0 && !vis[i]){
                vis[i] = true;
                que.add(i);
            }
        }

        while(!que.isEmpty()){
            int out = que.poll();

            for(int ele: adj.get(out)){
                inOrder[ele]--;

                if(inOrder[ele] == 0 && !vis[ele]){
                    vis[ele] = true;
                    que.add(ele);
                }
            }

            topo.add(out);
        }
    }

    // Leetcode soln
    private static void funcLL(int n, ArrayList<ArrayList<Integer>> adjList,
                      int[] inDegree, int[] ans) {
        Queue<Integer> que = new LinkedList<>();
        for(int i = 0; i < n; i++) {
            if(inDegree[i] == 0) que.add(i);
        }
        int cnt = 0;
        if(que.isEmpty()) {
            ans[0] = 2;
            return;
        }

        while(!que.isEmpty()) {
            int out = que.poll();
            ans[cnt++] = out;

            for(int node: adjList.get(out)) {
                inDegree[node]--;
                if(inDegree[node] == 0) {
                    que.add(node);
                }
            }
        }

        if(cnt != n) ans = new int[0];
    }
}
