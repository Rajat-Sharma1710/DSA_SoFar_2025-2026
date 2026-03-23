package com.leetcode;

import java.util.*;

public class New {
    public static void main(String[] args) {
        int[][] nums = {{0,1},{0,2},{0,3}};

        int res = specialNodes(4, nums, 1, 2, 3);
        System.out.println(res);
    }

    public static int specialNodes(int n, int[][] edges, int x, int y, int z) {
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }

        for(int[] arr: edges) {
            adjList.get(arr[0]).add(arr[1]);
            adjList.get(arr[1]).add(arr[0]);
        }

        int[] dis1 = bfs(n, adjList, x);
        int[] dis2 = bfs(n, adjList, y);
        int[] dis3 = bfs(n, adjList, z);

        int res = 0;
        for(int i = 0; i < n; i++) {
            int[] dis = {dis1[i], dis2[i], dis3[i]};
            Arrays.sort(dis);

            int a = dis[0];
            int b = dis[1];
            int c = dis[2];
            if((a * a) + (b * b) == (c * c)) res++;
        }

        return res;
    }

    private static int[] bfs(int n, List<List<Integer>> adjList, int node) {
        int[] res = new int[n];
        Arrays.fill(res, -1);

        Queue<Integer> que = new LinkedList<>();
        que.add(node);
        res[node] = 0;

        while(!que.isEmpty()) {
            int rem = que.poll();

            for(int adjNode: adjList.get(rem)) {
                if(res[adjNode] == -1) {
                    res[adjNode] = res[rem] + 1;
                    que.add(adjNode);
                }
            }
        }

        return res;
    }
}
