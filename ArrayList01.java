import java.util.*;
import java.lang.*;

public class ArrayList01
{
    public static void main(String[] args) throws Exception
    {
        ArrayList<Integer> al = new ArrayList<>(20);

        ArrayList<Integer> al2 = new ArrayList<>(List.of(50, 60, 70, 80));

        al.add(20);
        al.addAll(al2);
        System.out.println(al.contains(60));
       try
       {
         System.out.println(al.get(9));
       }
       catch(IndexOutOfBoundsException e)
       {
        System.out.println(e);
       }

       /* for (Integer i : al) {
            System.out.println(i);
        } */

        Iterator iterator = al.iterator();

        while(iterator.hasNext())
        {
            System.out.println(iterator.next());
        }
    }
}