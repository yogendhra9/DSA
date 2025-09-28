package queue;

public class CustomQueue {
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;
    int end = 0;

    public CustomQueue() {
        this(DEFAULT_SIZE);
    }

    public CustomQueue(int size) {
        this.data = new int[size];
    }
    public boolean isFull()
    {
        return end==data.length-1;
    }
    public boolean isEmpty()
    {
        return end==0;
    }
    public void insert(int item)
    {
        if(isFull()) return;
        data[end] = item;
       end++;

    }
    public int remove() throws Exception
    {
        if(isEmpty()) throw new Exception("How tf can you remove from an empty queue");
        int removed = data[0];
        for(int i=1;i<end;i++)
        {
            data[i-1] = data[i];
        }
        end--;
        return removed;
    }
    public int front() throws Exception
    {
        if(isEmpty()) throw new Exception("How tf can you see the item in an empty queue");
       return data[0];
    }
    public void display()
    {
        for (int datum : data) {
            if(datum ==0) continue;
            System.out.print(datum + " ");
        }
        System.out.println("End") ;
    }



}
