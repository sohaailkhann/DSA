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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode curr=head;
        List<ListNode> kk=new ArrayList<>();
        while(curr!=null){
            kk.add(curr);
            curr=curr.next;
        }
        int removeIndex=kk.size()-n;
        if(removeIndex == 0){
            return head.next;
        }
        kk.get(removeIndex-1).next=kk.get(removeIndex).next;
        return head;
    }
}
