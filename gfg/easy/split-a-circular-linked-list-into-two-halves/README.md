# Split Linked List Into Halves

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a Circular linked list. The task is split into two Circular Linked lists. If there are an odd number of nodes in the given circular linked list then out of the resulting two halved lists, the first list should have one node more than the second list.

Return heads of the two linked lists formed.

 **Examples :** 

```
Input: list[] = [10, 4, 9]
Output: [10, 4], [9]

Explanation: After dividing linked list into 2 parts, the first part contains 10, 4 and second part contain only 9.

``` ```
Input: list[] = [10, 4, 9, 10]
Output: [10, 4], [9, 10]

Explanation: After dividing linked list into 2 parts, the first part contains 10, 4 and second part contain 9, 10.
```

## Solution

**Language:** Java  
**Runtime:** 1.27 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T04:39:38.705Z  

```java
/* Circular Linked List Node Structure
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}
*/

// class Solution {
//     public ArrayList<Node> splitList(Node head) {
//         Node temp=head;
//         while(temp.next!=head){
//             temp=temp.next;
//         }
//         temp.next=null;
        
//         Node slow=head;
//         Node fast=head;
//         while(fast.next!=null && fast.next.next!=null){
//             slow=slow.next;
//             fast=fast.next.next;
//         }
//         Node curr=slow.next;
//         slow.next=head;
//         Node temp1=curr;
//         while(temp1.next!=null){
//             temp1=temp1.next;
//         }
//         temp1.next=curr;
//         return new ArrayList<>(Arrays.asList(head,curr));
        
        
        
//     }
// }


class Solution {
    public ArrayList<Node> splitList(Node head) {
        Node slow=head;Node fast=head;
        while(fast.next!=head && fast.next.next!=head){
            slow=slow.next;
            fast=fast.next.next;
        }
        if(fast.next.next==head){
            fast=fast.next;
        }
        Node curr=slow.next;
        fast.next=curr;
        slow.next=head;
        return new ArrayList<Node>(Arrays.asList(head,curr));
        
        
    }
}





```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/split-a-circular-linked-list-into-two-halves/1)