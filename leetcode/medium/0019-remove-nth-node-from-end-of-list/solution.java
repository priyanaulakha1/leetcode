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
// class Solution {
//     public ListNode removeNthFromEnd(ListNode head, int n) {
//         int length=0;
//         ListNode temp=head;
//         while(temp!=null){
//             temp=temp.next ;
//             length++;
//         }
//         temp=head;
//         if(length==1) return null;
//         if(n==length){
//             head=head.next;
//         }
//         for(int i=0;i<length-n-1;i++){
//             temp=temp.next;
//         }
//         temp.next=temp.next.next;
//         return head;
//     }
// }

// with slow fast pointer
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode slow = head;ListNode fast = head;
        for(int i=1; i<=n; i++){
            fast = fast.next;
        }
        if(fast == null) return head.next;
        while(fast.next != null){
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
        return head;
    }
}