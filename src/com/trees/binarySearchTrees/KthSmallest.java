package com.trees.binarySearchTrees;

public class KthSmallest {
    static int cnt = 0;
    static int num = 0;
    public static void main(String[] args) {
        int[] arr = {12, 25, 30, 37, 40, 50, 60, 62, 70, 75, 87};
        Node root = Node.construct(arr, 0, arr.length - 1);
        kthSmallest(root, 4);
        System.out.println(num);
    }

    private static void kthSmallest(Node root, int k) {
        if(root == null) return;
        func(root,k);
    }

    private static boolean func(Node root, int k) {
        if(root.left != null) {
            if(func(root.left, k)) return true;
        }
        cnt++;
        if(cnt == k) {
            num = root.val;
            return true;
        }

        if(root.right != null) {
            if(func(root.right, k)) return true;
        }
        return false;
    }
}
