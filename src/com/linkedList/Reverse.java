package com.linkedList;

public class Reverse {
    public static void main(String[] args) {
        ListNode head = ListNode.ll3();
        head = reverse(head, null);
        ListNode temp = head;
        while(temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }

    private static ListNode reverse(ListNode curr, ListNode prev) {
        if(curr == null) return prev;
        ListNode next = curr.next;
        curr.next = prev;
        return reverse(next, curr);
    }
}
