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
        ListNode head=new ListNode(0);
        ListNode last=head;
        PriorityQueue<ListNode> pq=new PriorityQueue<>((a,b)->a.val-b.val);
        
        for(int i=0;i<lists.length;i++){
            ListNode ptr=lists[i];
            if(ptr!=null){
                pq.add(ptr);
            }
            


        }
        while(!pq.isEmpty()){
            ListNode ptr= pq.remove();
            last.next=ptr;
            last=ptr;
            if(ptr.next!=null){
                pq.add(ptr.next);
            }
            
        }
        return head.next;

        
    }
}