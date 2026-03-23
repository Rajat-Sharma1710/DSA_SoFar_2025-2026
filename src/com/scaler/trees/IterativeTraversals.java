package com.scaler.trees;

import com.sun.source.tree.Tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import static com.scaler.trees.Implementation.getComplexTree1;

public class IterativeTraversals {
    public static void main(String[] args) {
        TreeNode root = getComplexTree1();
        List<Integer> list = new ArrayList<>();
//        inOrder(root, list);
//        System.out.println(list);
//        list = new ArrayList<>();
        postOrder(root, list);
    }

     /*
                 1
            2       10
           4  5   11  12
         8  6   7

     */

    private static void inOrder(TreeNode root, List<Integer> list) {
        if(root == null){
            return;
        }

        Stack<TreeNode> st = new Stack<>();
        TreeNode curr = root;
        while(curr != null || !st.isEmpty()) {

            while(curr != null){
                st.push(curr);
                curr = curr.left;
            }

            TreeNode rem = st.pop();
            list.add(rem.val);
            if(rem.right != null) {
                curr = rem.right;
            }
        }
    }

    private static void preOrder(TreeNode root, List<Integer> list) {

    }

    private static void postOrder(TreeNode root, List<Integer> list) {
        Stack<TreeNode> st = new Stack<>();
        TreeNode curr = root;
        while(curr != null || !st.isEmpty()) {

            while(curr != null) {
                st.push(curr);
                curr = curr.left;
            }

            curr = st.peek();
            if(curr.right != null) {
                st.push(curr.right);
                curr = curr.right;
            } else {
                list.add(st.pop().val);
            }
        }
    }
}
