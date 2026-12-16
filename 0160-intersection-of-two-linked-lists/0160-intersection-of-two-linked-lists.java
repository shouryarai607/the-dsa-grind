/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int c1=0, c2=0;
        ListNode curr1 = headA;
        ListNode curr2 = headB;
        while(curr1 != null){
            curr1 = curr1.next;
            c1++;
        }
        while(curr2 != null){
            curr2 = curr2.next;
            c2++;
        }
        int d = Math.max(c1, c2) - Math.min(c1, c2);
        curr1 = headA;
        curr2 = headB;
        for(int i=0;i<d;i++){
            if(c1 > c2){
                curr1 = curr1.next; 
            }else{
                curr2 = curr2.next;
            }
        }
        for(int i=0;i<Math.min(c1, c2);i++){
            if(curr1 == curr2){
                return curr1;
            }
            curr1 = curr1.next;
            curr2 = curr2.next;
        }
        return null;
    }
}