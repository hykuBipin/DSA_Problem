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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(k<0) throw new IllegalArgumentException ("K should be positive");

        if(head==null || k == 0 ) return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode groupPrev = dummy;
        
        while(true)
        {
            ListNode kth = groupPrev;

            for(int i=0; i< k && kth != null ; i++)
            {
                kth = kth.next;
            }

            //Edge case
            if(kth == null)
            {
                break;
            }

            ListNode groupNext = kth.next;

            //reverse K node of group
            ListNode prev    = groupNext;
            ListNode current = groupPrev.next;

            while(current != groupNext)
            {
                ListNode next = current.next;

                current.next = prev;

                prev = current;
                current = next;
            }

            //rearrange the elements 
            ListNode temp = groupPrev.next;

            groupPrev.next = kth;

            groupPrev = temp;
        }
        return dummy.next;
    }
}

// Time Complexity
// O(n)

// Space Complexity
// O(1)