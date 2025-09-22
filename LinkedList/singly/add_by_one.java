package LinkedList.singly;


class ListNode1 {
    int val;
    ListNode1 next;

    ListNode1() {
        val = 0;
        next = null;
    }

    ListNode1(int data1) {
        val = data1;
        next = null;
    }

    ListNode1(int data1, ListNode1 next1) {
        val = data1;
        next = next1;
    }
}


class Solution2 {
    public ListNode1 addOne(ListNode1 head) {
        ListNode1 new_head = reverse(head);
        ListNode1 temp = new_head;
        ListNode1 temp2 = new_head;
        ListNode1 new_node = new ListNode1(1);
        if(new_head.val <9)
        {
            new_head.val = new_head.val+1;
            return reverse(new_head);
        }

        while(temp2.next!=null)
        {
            temp2 = temp2.next;
        }
        if(temp2.val == 9)
        {
            new_head = new_node;
            new_node.next = new_head;
            temp = new_head.next;
            while(temp!=null)
            {
                temp.val =0;
                temp = temp.next;
            }
            return reverse(new_head);
        }
        else
        {
            while(temp.next!=null)
            {
                temp.val=0;
                temp = temp.next;
            }
            temp.val = temp.val+1;
            return reverse(new_head);

        }



    }
    public ListNode1 reverse(ListNode1 head)
    {
        ListNode1 prev = null;
        ListNode1 current = head;
        ListNode1 Next = current.next;
        while(current!=null)
        {

            current.next = prev;
            prev = current;
            current  = Next;
            if(Next!=null)
            {
                Next = Next.next;
            }
        }
        return prev;

    }

}

