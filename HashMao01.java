import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.*;

public class HashMao01 {
    public static void main(String[] args) {
        TreeMap <String, Integer> playerScores = new TreeMap<>(Collections.reverseOrder());
        playerScores.put("Mahii", 60);
        playerScores.put("Honey", 65);
        playerScores.put("Harsh", 90);
        playerScores.put("Krish", 70);
        playerScores.put("Viren", 72);
        System.out.println(playerScores);

        HashMap<String, Integer> playerScores1 = new HashMap<>();
        playerScores1.putAll(playerScores);
         
        playerScores1.replace("Mahii", 85);
        playerScores1.replace("Honey", 60);

       Iterator<Map.Entry<String, Integer>> it = playerScores.entrySet().iterator();
       
       while (it.hasNext()) 
       {
        
       }

    }
}
