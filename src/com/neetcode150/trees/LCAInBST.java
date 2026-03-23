package com.neetcode150.trees;

import com.trees.binarySearchTrees.Node;

public class LCAInBST {
    public static void main(String[] args) {
        int[] arr = {0,2,3,4,5,6,7,8,9};
        Node root = Node.construct(arr, 0, arr.length - 1);

        Node lca = lowestCommonAncestor(root, new Node(3), new Node(4));
        System.out.println(lca.val);
    }

    private static Node lowestCommonAncestor(Node root, Node p, Node q) {
        if(root.val == p.val) return p;
        if(root.val == q.val) return q;
        if(p.val < root.val && root.val < q.val) {
            return root;
        }
        if(q.val < root.val && root.val < p.val) {
            return root;
        }

        if(p.val < root.val) {
            return lowestCommonAncestor(root.left, p, q);
        } else {
            return lowestCommonAncestor(root.right, p, q);
        }
    }
}
