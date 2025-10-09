import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

class Task implements Serializable
{
    private int id;
    private String description;
    private boolean isDone;
    public int getId(){  return id;}
    public void setId(int id){ this.id = id; }
    public String getDescription(){ return description;}
    public void setDescription(String description) { this.description = description;}
    public boolean getIsId(){return isDone;}
    public void setIsId(boolean isDone){ this.isDone = isDone;}

    public Task(){}
    public Task(int id, String description, boolean isDone)
    {
        setDescription(description);
        setId(id);
        setIsId(isDone);
    }

    public String toString()
    {
        return "Id : " + id +
              "\nDescription : " + description +
              "\nTask is done = " + isDone;
    }
}


public class ToDoList {
   public static void main(String[] args) 
   {
     ArrayList<Task> taskList = new ArrayList<>();
     try{
     FileInputStream fis = new FileInputStream("Task.txt");
     ObjectInputStream ois = new ObjectInputStream(fis);
     for (int i = 0; i<ois.readInt(); i++)
     {
       Task task1 = (Task)ois.readObject();
       taskList.add(task1);
       System.out.println(task1);
     }

     }
     catch(Exception e)
     {
        System.out.println(e);
     }
     System.out.println("1 : Add New Task \n2 : Mark Task as Done \n3 : Delete Task \n4 : View All Task \n5 : Save & Load Using ");
     Scanner sc = new Scanner(System.in);
     int tempid ;

     while (true)
     {
        System.out.println("Choose the option u want to do :");
        int a =sc.nextInt();
        sc.nextLine();
        switch (a) {
            case 1:
               try{
                System.out.println("Enter Id for Your Task : ");
                tempid = sc.nextInt();
                sc.nextLine(); 
                System.out.println("Enter Description for your Task : ");
                String desc = sc.nextLine();
                taskList.add(new Task(tempid, desc, false));
               }
               catch(Exception e)
               {  
                   System.out.println(e);
               }
                break;
            case 2 :
                System.out.println("Enter Task Id : ");
                tempid = sc.nextInt();
                for (Task t : taskList) {
                    if(t.getId() == tempid)
                    {
                        t.setIsId(true);
                        System.out.println(t);
                    }
                    else{
                        System.out.println("try diffrent ID :");
                    }
                }
                break;
            case 3 :
                System.out.println("Enter Task Id : ");
                tempid = sc.nextInt();
                for (Task t : taskList) {
                    if (t.getId() == tempid)
                    {
                        taskList.remove(t);
                        System.out.println("Task is Removed.");
                    }
                    else {
                        System.out.println("try diffrent Id : ");
                    }
                }
                
                break;
            case 4 :
                for (Task task : taskList) {
                    System.out.println(task);
                }
                break;
            case 5 :
            try{
                FileOutputStream fos = new FileOutputStream("Task.txt");
                ObjectOutputStream oos = new ObjectOutputStream(fos);
                oos.writeInt(taskList.size());
                for (Task task : taskList) {
                    oos.writeObject(task);
                }
                System.out.println("saved Thank You! ");
                fos.close();
                oos.close();
                System.exit(0);
            }
            catch(Exception e)
            {
                System.out.println(e);
            }
            
            break;

            default:
                System.out.println("Choose only from 1 to 5..");
                break;
        }
     } 
   }   
}
