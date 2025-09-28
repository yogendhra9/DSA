package queue;

public class QueueMain {
    public static void main(String[] args) {
        
        CustomQueue queue = new CustomQueue(5);
        queue.insert(2);
        queue.insert(2);
        queue.insert(2);
        queue.insert(2);
        queue.insert(2);

        queue.display();

    }

}
