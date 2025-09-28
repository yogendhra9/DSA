package stack;

public class DynamicStack extends Implementation{
    public DynamicStack()
    {
        super();
    }
    public DynamicStack(int size)
    {
        super(size);
    }
    @Override
    public boolean push(int item)
    {
        //this takes care of the array which is full by creating a temp array with double the size of the previously defined array
        if(this.isFull()) {
            int[] temp = new int[data.length*2];
            for(int i=0;i<data.length;i++)
            {
                temp[i] = data[i];
            }
            data = temp;
        }
        //If else push item normally
        return super.push(item);
    }

}
