import java.io.FileOutputStream;
import java.util.*;

public class Properties01
{
    public static void main(String[] args) throws Exception
    {
       Properties p = new Properties();
       p.setProperty("Brand", "MacBook Pro");
       p.setProperty("Processor", "MacOs");
       p.setProperty("Chip", "Apple Mac4 chip");

       p.store( new FileOutputStream("C:/Users/HP/OneDrive - Sheridan College/Desktop/coding/java/Oops/Collection framework/ArrayList/MyLaptop.txt"), "Laptop");
    }
}