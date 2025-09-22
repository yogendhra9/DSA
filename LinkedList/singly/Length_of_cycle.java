package LinkedList.singly;

import java.util.HashMap;

public class Length_of_cycle {

    public static void main(String[] args) {
        // Example: create a list with a cycle manually
        LisNode head;
        LisNode node1 = new LisNode(1);
        LisNode node2 = new LisNode(2);
        LisNode node3 = new LisNode(3);
        LisNode node4 = new LisNode(4);
        LisNode node5 = new LisNode(5);
        LisNode node6 = new LisNode(6);
         head = node1;
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        node5.next = node6;
        node6.next = node2; // creates a cycle back to node2

        Solution1 sol = new Solution1();
        int loopLength = sol.lengthOfLoop(node1);
        LisNode looplength1 = sol.start_node(node1);


        System.out.println("Length of loop: " + loopLength);
        System.out.println("Length of loop: " + looplength1.val);
    }
}
// Definition for singly-linked list
class LisNode {
    int val;
    LisNode next;
    LisNode() {}
    LisNode(int val) { this.val = val; }
    LisNode(int val, LisNode next) { this.val = val; this.next = next; }
}

class Solution1 {
    // Detect cycle and return its length if present
    public int lengthOfLoop(LisNode head) {
        HashMap<LisNode,Integer> map = new HashMap<>();
        int slow =1;
        LisNode temp = head;
       map.put(temp,0);
       temp = temp.next;

       while(temp!=null) {
           if (map.containsKey(temp))
           {
               return slow-map.get(temp);
           }
           map.put(temp,slow);
           temp = temp.next;
           slow++;
       }
        return 0; // placeholder
    }
    public LisNode start_node(LisNode head)
    {
        LisNode fast = head;
        LisNode slow = head;
        LisNode temp = null;
        while( fast!= null && fast.next!=null )
        {
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast)
            {
                temp = head;

                while(temp!=slow)
                {
                    temp = temp.next;
                    slow = slow.next;
                }
                return temp;
            }

        }

        return null;

    }
}



