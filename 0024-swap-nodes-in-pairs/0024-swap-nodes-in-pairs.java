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
    public ListNode swapPairs(ListNode head) {
        if(head == null || head.next == null ){
            return head;
        }

        ListNode first = head;
        ListNode second = head.next;
        ListNode prev = null;

        while(first != null && second != null){
            ListNode nex = second.next;
            second.next = first;
            first.next = nex;
            if(prev != null){
                prev.next = second;
            }else{
                head = second;
            }

            prev = first;
            first = nex;
            if(nex != null){
                second = nex.next;
            }else{
                second = null;
            }
        }
        return head;
    }
}