/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists == null || lists.length==0)
        return null;
        return divideAndMerge(lists, 0, lists.length - 1);
        
    }

    private ListNode divideAndMerge(ListNode[] list, int left, int right) {
        if(left == right)
        return list[left];

        int mid = left + (right-left)/2;
        ListNode l1 = divideAndMerge(list, left, mid);
        ListNode l2 = divideAndMerge(list, mid+1, right);
        return mergeTwoSortedLists(l1, l2);
    }

    private ListNode mergeTwoSortedLists(ListNode l1, ListNode l2)    {  
        ListNode temp = new ListNode(-1); // Anchored at -1
        ListNode current = temp;          // Moves forward

        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                current.next = l1;
                l1 = l1.next;
            } else {
                current.next = l2;
                l2 = l2.next;
            }
            current = current.next;
        }

        current.next = (l1 != null) ? l1 : l2;

        return temp.next;
    }
}
