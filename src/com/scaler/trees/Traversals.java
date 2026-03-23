package com.scaler.trees;

import java.util.ArrayDeque;
import java.util.Queue;

import static com.scaler.trees.Implementation.getTree;
import static com.scaler.trees.Implementation.getTree1;

public class Traversals {
    static int cnt;
    public static void main(String[] args) {
        TreeNode tree = getTree();
//        System.out.println("Preorder traversal -> ");
//        preOrder(tree);
//        System.out.println("\nInorder traversal -> ");
//        inOrder(tree);
//        System.out.println("\nPostorder traversal -> ");
//        postOrder(tree);
//        int ans = sumOfNodes(tree);
//        System.out.println(ans);

        countNodes(getTree1());
        System.out.println(cnt);

//        int sum = sumOfLeftLeaves(tree, false);
//        System.out.println(sum);
    }

    private static int sumOfLeftLeaves(TreeNode tree, boolean isLeft) {
        if(tree == null) {
            return 0;
        }
        if(tree.left == null && tree.right == null){
            if(isLeft){
                return tree.val;
            }
        }
        return sumOfLeftLeaves(tree.left, true)
                + sumOfLeftLeaves(tree.right, false);
    }

    private static void preOrder(TreeNode root){
        if(root == null) return;
        System.out.print(root.val + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    private static void inOrder(TreeNode root){
        if(root == null) return;
        inOrder(root.left);
        System.out.print(root.val + " ");
        inOrder(root.right);
    }

    private static void postOrder(TreeNode root){
        if(root == null) return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.val + " ");
    }

    private static int height(TreeNode root) {
        if(root == null) return 0;
        int leftHei = height(root.left);
        int rightHei = height(root.right);

        return Math.max(leftHei, rightHei) + 1;
    }

    private static int noOfNodes(TreeNode root) {
        if(root == null) return 0;
        int left = noOfNodes(root.left);
        int right = noOfNodes(root.right);

        return left + right + 1;
    }

    private static int sumOfNodes(TreeNode root) {
        if(root == null) return 0;
        int leftSum = sumOfNodes(root.left);
        int rightSum = sumOfNodes(root.right);

        return leftSum + rightSum + root.val;
    }

    private static void countNodes(TreeNode root) {
        cnt = 0;
        func(root, Integer.MIN_VALUE);
    }

    private static void func(TreeNode root, int maxTillNow) {
        if(root == null) {
            return;
        }
        if(root.val > maxTillNow){
            maxTillNow = root.val;
            cnt++;
        }
        func(root.left, maxTillNow);

        Queue<Integer> que = new ArrayDeque<>();


        func(root.right, maxTillNow);
    }
}
