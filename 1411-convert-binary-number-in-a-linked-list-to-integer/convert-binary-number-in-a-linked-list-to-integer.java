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
    public int getDecimalValue(ListNode head) {
        ListNode a=head;
        String s="";
        while(a!=null){
            int b=a.val;
            s=s+Integer.toString(b);
            a=a.next;
        }
        int c=Integer.parseInt(s,2);
        return c;
    }
}