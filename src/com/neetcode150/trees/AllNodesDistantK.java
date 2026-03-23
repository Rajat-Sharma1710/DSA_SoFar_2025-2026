package com.neetcode150.trees;

import com.trees.binaryTrees.Node;

import java.util.*;

public class AllNodesDistantK {
    public static void main(String[] args) {
        Node root = Node.implementation_Kdis();
        Node target = root.left;
        int k = 2;
        List<Integer> ans = new ArrayList<>();

//        Map<Node, Node> parentMap = new HashMap<>();
//        buildParentMap(root, parentMap, null);
//
//        Queue<Pair> que = new LinkedList<>();
//        que.add(new Pair(k, target));
//        Set<Node> vis = new HashSet<>();
//        while(!que.isEmpty()) {
//            Pair rem = que.poll();
//            Node node = rem.node;
//            int dis = rem.dis;
//            if(dis == 0) {
//                ans.add(node.val);
//                continue;
//            }
//            vis.add(rem.node);
//
//            // left child
//            if(node.left != null && !vis.contains(node.left)) {
//                que.add(new Pair(dis - 1, node.left));
//            }
//
//            // right child
//            if(node.right != null && !vis.contains(node.right)) {
//                que.add(new Pair(dis - 1, node.right));
//            }
//
//            // parent node
//            Node parent = parentMap.get(node);
//            if(parent != null && !vis.contains(parent)) {
//                que.add(new Pair(dis - 1, parent));
//            }
//        }
//        System.out.println(ans);
        Map<Node, List<Node>> map = new HashMap<>();
        build(root, null, map);

        for(Map.Entry<Node, List<Node>> entry: map.entrySet()) {
            System.out.print(entry.getKey().val + " -> ");
            for(Node node: entry.getValue()) {
                System.out.print(node.val + " ");
            }

            System.out.println();
        }
    }

    private static void buildParentMap(Node root, Map<Node, Node> parentMap, Node parent) {
        if (root == null) return;
        parentMap.put(root, parent);

        buildParentMap(root.left, parentMap, root);
        buildParentMap(root.right, parentMap, root);
    }

    public static void build(Node node, Node parent, Map<Node, List<Node>> map){
        if(node != null && parent != null){
            if(!map.containsKey(node)){
                map.put(node, new ArrayList<>());
            }
            if(!map.containsKey(parent)){
                map.put(parent, new ArrayList<>());
            }
            map.get(node).add(parent);
            map.get(parent).add(node);
        }
        if(node != null){
            build(node.left, node, map);
            build(node.right, node, map);
        }
    }
}

class Pair {
    int dis;
    Node node;
    public Pair(int dis, Node node) {
        this.dis = dis;
        this.node = node;
    }
}
