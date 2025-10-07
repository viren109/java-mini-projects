import java.util.PriorityQueue;

public class PriorityQueue01 {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(4);
        pq.add(1);
        pq.add(3);
        pq.add(2);

        System.out.println(pq);
        pq.poll();
        pq.poll();
        System.out.println(pq);
    }
}
