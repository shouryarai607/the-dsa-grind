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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || head.next == null || k == 0){
            return head;
        }

        ListNode curr = head;
        int count = 1;

        while(curr.next != null){
            curr = curr.next;
            count++;
        }
        k = k % count;

         if(k == 0){
            return head;
        }

        int steps = count - k;
        curr.next = head;
        ListNode newtail = head;

        for(int i=1;i<steps;i++){
            newtail = newtail.next;
        }

        head = newtail.next;
        newtail.next = null;

        return head;
    }
}