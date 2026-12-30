# Palindrome Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given the `head` of a singly linked list, return `true` *if it is a **palindrome** or* `false` *otherwise*.

 

 **Example 1:** 

```
Input: head = [1,2,2,1]
Output: true

```

 **Example 2:** 

```
Input: head = [1,2]
Output: false

```

 

 **Constraints:** 

- The number of nodes in the list is in the range `[1, 105]`.
- `0 <= Node.val <= 9`

 

 **Follow up:** Could you do it in `O(n)` time and `O(1)` space?

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 73.48%)  
**Memory:** 94.1 MB (beats 43.71%)  
**Submitted:** 2026-12-30T13:55:52.479Z  

```java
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




// class Solution{
//     public boolean isPalindrome(ListNode head){
//         ListNode copy = new ListNode(0);
//         ListNode temp = copy;
//         ListNode curr = head;

//         // Create a copy of original list
//         while(curr != null) {
//             temp.next = new ListNode(curr.val);
//             temp = temp.next;
//             curr = curr.next;
//         }

//         ListNode prev=null;
//         curr=head;
//         ListNode forw=null;
//         while(curr!=null){
//             forw=curr.next;
//             curr.next=prev;
//             prev=curr;
//             curr=forw;
//         }
//         ListNode first = copy.next;
//         ListNode second = prev;

//         while(first != null) {
//             if(first.val != second.val) return false;

//             first = first.next;
//             second = second.next;
//         }

//         return true;
        
        
//     }
// }



class Solution{
    public boolean isPalindrome(ListNode head){
        if(head == null || head.next == null) return true;
        ListNode slow=head;
        ListNode fast=head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode curr=slow.next;
        ListNode prev=null;ListNode forw=null;
        while(curr!=null){
            forw=curr.next;
            curr.next=prev;
            prev=curr;
            curr=forw;
        }
        ListNode temp=head;
        while(prev!=null){
            if(prev.val!=temp.val) return false;
             prev=prev.next;
             temp=temp.next;
        }
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/palindrome-linked-list/)