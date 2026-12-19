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
        if(head == null || k == 1){
            return head;
        }

        ListNode curr = head;
        int size = 0;
        while(curr != null){
            curr = curr.next;
            size++;
        }
        int rev = size / k;

        ListNode currHead = head;
        ListNode groupPrev = null;

        for(int j=0;j<rev;j++){

            ListNode prev = null;
            curr = currHead;

            ListNode nextGroup = currHead;

            for(int i = 0; i < k; i++){
                nextGroup = nextGroup.next;
            }
            
            for(int i=0;i<k;i++){
                ListNode nex = curr.next;
                curr.next = prev;
                prev = curr;
                curr = nex;
            }
            if(j==0){
                head = prev;
            }else {
                groupPrev.next = prev;
            }
            currHead.next = nextGroup;

            groupPrev = currHead;
            currHead = nextGroup;
        }
        return head;
    }
}