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
//     public boolean isPalindrome(ListNode head) {
//         ArrayList<Integer> arr=new ArrayList<>();
//         ListNode temp=head;
//         while(temp!=null){
//             arr.add(temp.val);
//             temp=temp.next;
//         }

//         int i=0;int j=arr.size()-1;
//         while(i<=j){
//             if(arr.get(i)!=arr.get(j)) return false;
//             i++;j--;
//         }
//         return true;
//     }
// }




class Solution{
    public boolean isPalindrome(ListNode head){
        ListNode copy = new ListNode(0);
        ListNode temp = copy;
        ListNode curr = head;

        // Create a copy of original list
        while(curr != null) {
            temp.next = new ListNode(curr.val);
            temp = temp.next;
            curr = curr.next;
        }

        ListNode prev=null;
        curr=head;
        ListNode forw=null;
        while(curr!=null){
            forw=curr.next;
            curr.next=prev;
            prev=curr;
            curr=forw;
        }
        ListNode first = copy.next;
        ListNode second = prev;

        while(first != null) {
            if(first.val != second.val) return false;

            first = first.next;
            second = second.next;
        }

        return true;
        
        
    }
}