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
    public int pairSum(ListNode head) 
    {
        ListNode slow = head;
        ListNode fast = head.next;

        while(fast!=null && fast.next!=null)
        {
            fast = fast.next.next;
            slow = slow.next;
        }  

        ListNode temp = slow.next;
        slow.next = null; 

        slow=temp;

        ListNode Next = slow;
        ListNode prev = null;

        while(slow!=null)
        {
            Next = slow.next;
            slow.next=prev;
            prev=slow;
            slow=Next;
        } 

        fast = head;
        int Max = 0;

        while(prev!=null && fast!=null)
        {
            int sum = prev.val+fast.val;

            Max=Math.max(sum,Max);

            prev=prev.next;
            fast=fast.next;
        }

        return Max;
    }
}
