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
    public ListNode sortList(ListNode head) {
       
        // if(head==null)return head;
        // ListNode last=null;
        // ListNode temp=head;
        // ListNode tempnext=temp.next;
        // while(last!=head){
        //     while(tempnext!=null && last!=tempnext){
        //          if(temp.val>tempnext.val){
        //              int t=temp.val;
        //             temp.val=tempnext.val;
        //             tempnext.val=t;
        //          }
        //         temp=temp.next;
        //         tempnext=tempnext.next;
        //     }
        //     last=temp;
        //     temp=head;
        //     tempnext=temp.next;
        //  }
        //  return head;
        if (head == null || head.next == null) {
            return head;
        }

        // Find the middle of the linked list
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;

        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        // Divide the list into two halves
        prev.next = null;

        // Sort both halves
        ListNode left = sortList(head);
        ListNode right = sortList(slow);

        // Merge sorted halves
        return merge(left, right);
    }

    public ListNode merge(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        while (l1 != null && l2 != null) {

            if (l1.val <= l2.val) {
                current.next = l1;
                l1 = l1.next;
            } else {
                current.next = l2;
                l2 = l2.next;
            }

            current = current.next;
        }

        if (l1 != null) {
            current.next = l1;
        }

        if (l2 != null) {
            current.next = l2;
        }

        return dummy.next;
    }
}
 