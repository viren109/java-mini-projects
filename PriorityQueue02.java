import java.util.*;;

public class PriorityQueue02 {
    public static void main(String[] args) {
        List<Integer> GameList = new ArrayList<>(List.of(30, 70, 10, 90, 50));
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        pq.addAll(GameList);
        System.out.println(pq);
        

        pq.poll();
        pq.poll();
    }
}
