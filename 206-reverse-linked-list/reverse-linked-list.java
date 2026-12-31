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
    public ListNode reverseList(ListNode head) {
        //Base case
        if(head == null) return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = null;
        ListNode current = head;

        while(current != null)
        {
            // 1. Save next node
            ListNode next =  current.next;
          
            // Reverse pointer
            current.next = prev;

            //move prev to current
            prev = current;

            //Move current to next
            current = next; 
 
        }
        return prev;
    }
}

// Complexity	Value	Reason
// Time	O(n)	Visit every node once
// Space	O(1)	Only three pointer variables