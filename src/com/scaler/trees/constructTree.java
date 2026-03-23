package com.scaler.trees;

import java.util.HashMap;
import java.util.Map;

public class constructTree {
    public static void main(String[] args) {
        int[] inOrder = {6, 4, 7, 2, 5, 1, 10, 3, 12, 11, 13};
        int[] postOder = {6, 7, 4, 5, 2, 10, 12, 13, 11, 3, 1};
        int st = 0, end = inOrder.length - 1;
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i <= end; i++) {
            map.put(inOrder[i], i);
        }
        TreeNode root = func(st, end, end, inOrder, postOder, map);
        inOrder(root);
        System.out.println();
        postOrder(root);
    }

    private static TreeNode func(int st, int end, int rootPos, int[] inOrder, int[] postOrder
                            ,Map<Integer, Integer> map) {
        if(st > end) return null;
        TreeNode root = new TreeNode(postOrder[rootPos]);
        int indx = map.get(root.val);
        root.left = func(st, map.get(root.val) - 1, rootPos - (end - indx) - 1, inOrder, postOrder, map);
        root.right = func(map.get(root.val) + 1, end, rootPos - 1, inOrder, postOrder, map);
        return root;
    }

    private static void inOrder(TreeNode root) {
        if(root == null) return;

        inOrder(root.left);
        System.out.print(root.val + " ");
        inOrder(root.right);
    }

    private static void postOrder(TreeNode root) {
        if(root == null) return;

        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.val + " ");
    }
}
