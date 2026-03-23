package com.linkedList;

import java.util.List;

public class KReverse {
    public static void main(String[] args) {
        ListNode head = ListNode.LL3();
        int b = 2;
        head = reverseInKGroups(head, b);

        ListNode temp = head;
        while(temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }

    private static ListNode reverseInKGroups(ListNode head, int b) {
        ListNode newHead = new ListNode(-1);
        int rounds = getSize(head) / b;
        boolean isHeadTaken = false;
        ListNode prevTail = null;
        ListNode currTail = head;
        ListNode currHead = head;
        while(rounds-- > 0) {

            int indx = b;
            while (indx-- > 1) {
                currTail = currTail.next;
            }

            ListNode nextHead = currTail.next;
            currTail.next = null;
            currTail = reverse(currHead);
            if(!isHeadTaken) {
                newHead.next = currTail;
                isHeadTaken = true;
            } else {
                prevTail.next = currTail;
            }
            currHead.next = nextHead;
            prevTail = currHead;

            currTail = nextHead;
            currHead = nextHead;
        }
        return newHead.next;
    }

    private static ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while(curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    private static int getSize(ListNode head) {
        ListNode temp = head;
        int cnt = 0;
        while(temp != null) {
            temp = temp.next;
            cnt++;
        }

        return cnt;
    }
}
