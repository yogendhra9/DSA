package LinkedList.doubly;

public class Double {
    private Node head;
    private Node tail;
    private int size;
    public  Double(){
        this.size = 0;
    }
    public void insert_first(int val)
    {
        Node node = new Node(val);
        node.next = head;
        node.prev = null;
        if(head!=null)
        {
            head.prev = node;   //if the list is empty this give null pointer exception.
        }
        head = node;
        if(tail == null)
        {
           tail = head;

        }
        size++;

    }
    public void display()
    {
        Node temp = head;
        Node temp1 = null;
        while(temp!=null)
        {
            System.out.print(temp.val + "->");
            temp1= temp;
            temp = temp.next;
        }
        System.out.println("END");
        while(temp1!=null)
        {
            System.out.print(temp1.val  + " -> ");
            temp1 = temp1.prev;
        }
        System.out.println("start");


    }
    private class Node
    {
        private int val;
        private Node next;
        private Node prev;
        public Node(int val)
        {
            this.val = val;
        }
        public Node(int val, Node next,Node prev)
        {
            this.val = val;
            this.next = next;
            this.prev = prev;
        }
    }
}
