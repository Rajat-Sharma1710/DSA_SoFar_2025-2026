package com.neetcode150.trees;

import com.trees.binaryTrees.Node;

import static com.trees.binaryTrees.DFSTraversal.preOrder;

public class FlattenBinaryTreeToLL {
    public static void main(String[] args) {
        Node root = Node.implementation();
        flattenBT(root);
        preOrder(root);
    }

    private static Node flattenBT(Node root) {
        if(root == null) return null;
        Node leftTail = flattenBT(root.left);
        Node rightTail = flattenBT(root.right);

        if(leftTail != null) {
            Node right = root.right;
            root.right = root.left;
            root.left = null;
            leftTail.right = right;
        }

        if(rightTail != null) return rightTail;
        if(leftTail != null) return leftTail;
        return root;
    }
}
