package stack;

public class Implementation {
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;
    int ptr = -1;

    public Implementation() {
        this(DEFAULT_SIZE);
    }

    public Implementation(int size) {
        this.data = new int[size];
    }

    public boolean push(int item) {
        if(isFull()) return false;
        ptr++;
        data[ptr] = item;
        return true;
    }

    public boolean isFull()
    {
        return ptr==data.length-1;
    }
    public boolean isEmpty()
    {
        return ptr==-1;
    }
    public int pop() throws Exception {
        if(isEmpty()) throw new Exception("stack is already empty!!");
        int removed = data[ptr];
        ptr--;
        return removed;
        // return data[ptr--];
    }
    public int peek() throws Exception {
        if(isEmpty()) throw new Exception("How tf can u see top in an empty stack!");
        else {
            return data[ptr];
        }
    }

}
