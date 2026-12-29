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




