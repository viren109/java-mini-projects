import java.util.*;

public class ArrayDeque01
{
    public static void main(String[] args) 
    {
       ArrayDeque<String> aq = new ArrayDeque<>(); 
       aq.addLast("One");
       aq.addFirst("Zero");
       aq.pollFirst();
       aq.addLast("Two");

       System.out.println(aq);
    }
}