import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class LinkedList01 {
    public static void main(String[] args) {

        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        // Add 1 million items to both
        for (int i = 0; i < 1000000; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        // Measure random access time
        long startTime = System.nanoTime();
        arrayList.get(500000);
        long endTime = System.nanoTime();
        System.out.println("ArrayList access: " + (endTime - startTime) + " ns");

        startTime = System.nanoTime();
        linkedList.get(500000);
        endTime = System.nanoTime();
        System.out.println("LinkedList access: " + (endTime - startTime) + " ns");
    }
}

