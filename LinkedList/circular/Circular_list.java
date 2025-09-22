package LinkedList.circular;

import LinkedList.singly.Linked_list;

public class Circular_list {
    private Node head;
    private Node tail;
    public int size;
    public Circular_list()
    {
        this.size=0;
        this.head = null;
        this.tail = null;
    }
    public void insert_first(int val)
    {
        Node node = new Node(val);

        if(head == null)
        {
            node.next = null;
            head = node;
            tail = node;
            size++;
            return;
        }
        System.out.println(node.value);
        tail.next = node;
        node.next = head;
        tail = node;
        size++;
    }
    public void display()
    {
        Node temp = head;
        if(head!=null)
        {
            do {
                {
                    System.out.print(temp.value +"->" );
                    temp = temp.next;
                }

            }

            while(temp!=head);
            System.out.println("END");


        }
    }
    public void delete(int val)
    {

        Node prev  = head;
        if(prev ==  null) return;
        if(head == tail)
        {
            head = null;
            tail = null;
            size--;
            return;

        }
        if(prev.value == val)
        {
           head = head.next;
           tail.next = head;
           size--;
           return;

        }

        while(prev!=tail)
        {
            if(prev.next.value == val)
            {
                prev.next = prev.next.next;
                size--;
                return;
            }
            prev = prev.next;
        }
    }

    private class Node
    {
        private int value;
        private Node next;
        public Node(int value)
        {
            this.value = value;
        }
        public Node(int value, Node next)
        {
            this.value = value;
            this.next = next;
        }
    }
}
