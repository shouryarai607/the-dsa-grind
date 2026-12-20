class Solution {

    public ListNode mergeTwoLists(ListNode l1, ListNode l2){
        if(l1 == null) return l2;
        if(l2 == null) return l1;
        if(l1.val <= l2.val){
            l1.next = mergeTwoLists(l1.next, l2);
            return l1;
        }else{
            l2.next = mergeTwoLists(l1, l2.next);
            return l2;
        }
    }

    public ListNode partitionAndMerge(int start, int end, ListNode[] lists){
        if(start > end){
            return null;
        }

        if(start == end){
            return lists[start];
        }
        int mid = start + (end - start) /2;
        ListNode l1 = partitionAndMerge(start, mid, lists);
        ListNode l2 = partitionAndMerge(mid+1, end, lists);

        return mergeTwoLists(l1, l2);
    }

    public ListNode mergeKLists(ListNode[] lists) {
        int k = lists.length;

        if(k == 0){
            return null;
        }
        return partitionAndMerge(0, k-1, lists);
    }
}