package com.trees.genericTrees;

import java.util.ArrayList;
import java.util.List;

import static com.trees.genericTrees.ImplementationWithEulerArray.implementation;

public class NodeToRootPath {
    public static void main(String[] args) {
        int[] euler_array = {10, 20, 50, -1, 60, -1, -1, 30, 70, -1, 80, 110, -1, 120,
                -1, -1, 90, -1, -1, 40, 130};
        Node root = implementation(euler_array);
        List<Node> ans = findPath1(root, 70);
        for(Node node: ans){
            System.out.print(node.val + " ");
        }
    }

    public static List<Node> findPath(Node root, int toFind){
        if(root.val == toFind){
            List<Node> ans = new ArrayList<>();
            ans.add(root);
            return ans;
        }

        for(Node child: root.children){
            List<Node> getChildPath = findPath(child, toFind);
            if(!getChildPath.isEmpty()){
                getChildPath.add(root);
                return getChildPath;
            }
        }
        return new ArrayList<>();
    }

    private static List<Node> findPath1(Node root, int val) {
        if(root.val == val) {
            List<Node> res = new ArrayList<>();
            res.add(root);
            return res;
        }
        for(Node child: root.children) {
            List<Node> list = findPath1(child, val);
            if(list != null) {
                list.add(root);
                return list;
            }
        }
        return null;
    }


























}
