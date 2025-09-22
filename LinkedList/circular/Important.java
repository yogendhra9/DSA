package LinkedList.circular;

public class Important {
    public static void main(String[] args) {
        Circular_list circular_list = new Circular_list();
        circular_list.insert_first(4);
        circular_list.insert_first(9);
        circular_list.insert_first(12);
        circular_list.insert_first(16);
        circular_list.display();
        circular_list.delete(16);
        System.out.println(circular_list.size);
        System.out.println();
//        circular_list.delete(4);
        circular_list.display();
    }
}
