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
//     public int pairSum(ListNode head) {
//         ArrayList<Integer> arr=new ArrayList<>();
//         ListNode curr=head;
//         while(curr!=null){
//             arr.add(curr.val);
//             curr=curr.next;
//         }
//         int maxtwin=0;
//         int i=0;int j=arr.size()-1;
//         while(i<j){
//             maxtwin=Math.max(maxtwin,arr.get(i)+arr.get(j));
//             i++;j--;
//         }
//         return maxtwin;
        
//     }
// }



class Solution {
    public int pairSum(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;
        while(fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode curr=slow.next;
        ListNode prev=null;
        ListNode forw=null;
        while(curr!=null){
            forw=curr.next;
            curr.next=prev;
            prev=curr;
            curr=forw;
        }
        ListNode temp=prev;
        ListNode temp1=head;
        int maxtwin=0;
        while(temp!=null){
            maxtwin=Math.max(maxtwin,temp1.val+temp.val);
            temp=temp.next;
            temp1=temp1.next;
        }
        return maxtwin;
    }
}