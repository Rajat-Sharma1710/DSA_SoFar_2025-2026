package com.scaler.trees;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import static com.scaler.trees.Implementation.getComplexTree1;

public class LevelOrderTraversal {
    public static void main(String[] args) {
        TreeNode root = getComplexTree1();
        List<List<Integer>> ans = levelOrder(root);

        System.out.println(ans);
    }

    private static List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> que = new LinkedList<>();
        que.add(root);
        int cnt = 1;

        List<List<Integer>> ans = new ArrayList<>();
        while(!que.isEmpty()) {
            List<Integer> list = new ArrayList<>();
            int temp = cnt;
            cnt = 0;
            while(temp-- > 0){
                TreeNode rem = que.poll();
                if(rem.left != null) {
                    cnt++;
                    que.add(rem.left);
                }
                if(rem.right != null) {
                    cnt++;
                    que.add(rem.right);
                }
                list.add(rem.val);
            }
            ans.add(list);
        }
        return ans;
    }
}
