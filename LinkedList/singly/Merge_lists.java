//package LinkedList.singly;
//
//// Definition for singly-linked list
//class ListNode {
//    int val;
//    LisNode next;
//    ListNode() {}
//    ListNode(int val) { this.val = val; }
//    ListNode(int val, LisNode next) { this.val = val; this.next = next; }
//}
//
//class Solution {
//    public LisNode mergeTwoLists(LisNode list1, LisNode list2) {
//        if (list1 == null && list2 == null) return null;
//        if (list1 == null) return list2;
//        if (list2 == null) return list1;
//        return helper(list1, list2);
//    }
//    // You’ll fill in this helper logic
//    private LisNode helper(LisNode temp1, LisNode temp2) {
//        LisNode head, tail;
//        if(temp1.val<temp2.val)
//        {
//            head = temp1;
//            tail = temp1;
//            temp1 = temp1.next;
//
//        }
//        else
//        {
//            head = temp2;
//            tail = temp2;
//            temp2 = temp2.next;
//
//        }
//        while(temp1!= null && temp2!=null)
//        {
//            if(temp1.val>=temp2.val)
//            {
//                tail.next = temp2;
//                temp2 =temp2.next;
//
//            }
//            else
//            {
//                tail.next = temp1;
//                temp1 = temp1.next;
//
//            }
//            tail = tail.next;
//
//        }
//       if(temp1 == null)
//       {
//           tail.next = temp2;
//       }
//       if(temp2 == null)
//       {
//           tail.next = temp1;
//       }
//      return head;
//    }
//}
//
//public class Merge_lists {
//    public static void main(String[] args) {
//        // Example: create two lists manually
//        LisNode list1 = new LisNode(1, new LisNode(2, new LisNode(3, new LisNode(4))));
//        LisNode list2 = new LisNode(5, new LisNode(6, new LisNode(7)));
//
//        Solution2 sol = new Solution2();
//        LisNode merged = sol.mergeTwoLists(list1, list2);
//
//        printList(merged);
//    }
//
//    private static void printList(LisNode head) {
//        LisNode curr = head;
//        while (curr != null) {
//            System.out.print(curr.val + " -> ");
//            curr = curr.next;
//        }
//        System.out.println("null");
//    }
//}
