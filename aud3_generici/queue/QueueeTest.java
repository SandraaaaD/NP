package queue;

public class QueueeTest {
    static void main(String[] args) {
        Queuee<String> queue = new Queuee<>();
        queue.add("X", 10);
        queue.add("Y", 1);
        queue.add("Z", 3);
//        System.out.println(queue.remove()); // Returns X
//        System.out.println(queue.remove()); // Returns Z
//        System.out.println(queue.remove()); // Returns Y

        String element;
        while ((element= queue.remove())!=null) {
            System.out.println(element);
        }
    }
}
