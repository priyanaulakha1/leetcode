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

// slow point approach 
// tc-->o(n)
// class Solution {
//     public ListNode deleteMiddle(ListNode head) {
//         if(head == null || head.next == null) {
//             return null;
//         }
//         ListNode slow = head;
//         ListNode fast = head;
//         ListNode prev = null;
//         while(fast != null && fast.next != null) {
//             prev = slow;
//             slow = slow.next;
//             fast = fast.next.next;
//         }
//         prev.next = slow.next;
//         return head;
//     }
// }

class Solution {
    public ListNode deleteMiddle(ListNode head) {
        if(head==null || head.next==null) return null;
        int length=0;
        ListNode temp=head;
        while(temp!=null){
            temp=temp.next;
            length++;
        }
        temp=head;
        for(int i=1;i<length/2;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        return head;
    }
}

