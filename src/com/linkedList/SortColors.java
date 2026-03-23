package com.linkedList;

import java.util.List;

public class SortColors {
    public static void main(String[] args) {
        ListNode head = ListNode.ll3();
        ListNode res = segregate(head);
        while(res != null) {
            System.out.print(res.val + " ");
            res = res.next;
        }
    }

    public static ListNode segregate(ListNode head) {
        // code here
        ListNode temp = head;
        ListNode head2 = new ListNode(-1);
        ListNode temp2 = head2;

        while(temp != null) {
            ListNode node = new ListNode(temp.val);
            temp2.next = node;
            temp2 = temp2.next;
            temp = temp.next;
        }

        ListNode head_2 = head2.next;
        head2.next = null;

        head_2 = reverse(head_2);
        // while(head_2 != null) {
        //     System.out.print(head_2.data);
        //     head_2 = head_2.next;
        // }
        ListNode li = head, lj = head;
        ListNode lk = head_2;
        int size = findSize(head);
        int i = 0, j = 0, k = size - 1;

        while(j <= k) {
            if(lj.val == 0) {
                int val = li.val;
                li.val = lj.val;
                lj.val = val;
                li = li.next;
                lj = lj.next;
                i++;
                j++;
            } else if(lj.val == 1) {
                lj = lj.next;
                j++;
            } else {
                int val = lj.val;
                lj.val = lk.val;
                lk.val = val;
                lk = lk.next;
                k--;
            }
        }
        System.out.println();
        return head;
    }

    private static ListNode reverse(ListNode head) {
        ListNode curr = head;
        ListNode prev = null;
        while(curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    private static int findSize(ListNode head) {
        ListNode temp = head;
        int cnt = 0;
        while (temp != null) {
            cnt++;
            temp = temp.next;
        }
        return cnt;
    }
}
