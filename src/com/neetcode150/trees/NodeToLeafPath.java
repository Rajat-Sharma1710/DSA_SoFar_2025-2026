package com.neetcode150.trees;

import com.trees.binaryTrees.Node;

import java.util.ArrayList;
import java.util.List;

public class NodeToLeafPath {
    public static void main(String[] args) {
        Node root = Node.implementation();
        List<String> list = new ArrayList<>();
        dfs(root, new StringBuilder(), list);
        System.out.println(list);
    }

    private static void dfs(Node node, StringBuilder sb, List<String> list) {
           if (node == null) return;

            int len = sb.length(); // Store current length for backtracking

            sb.append(node.val + "->");
            if (node.left == null && node.right == null) {
                    list.add(sb.toString());
            } else {
//                sb.append("->");
                dfs(node.left, sb, list);
                dfs(node.right, sb, list);
            }
            sb.setLength(len); // Backtrack
    }
}
