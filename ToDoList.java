class Task 
{
    private String id;
    private String description;
    private boolean isDone;
    public String getId(){  return id;}
    public void setId(String id){ this.id = id; }
    public String getDescription(){ return description;}
    public void setDescription(String description) { this.description = description;}
    public boolean getIsId(){return isDone;}
    public void setIsId(boolean isDone){ this.isDone = isDone;}

    public Task(){}
    public Task(String id, String description, boolean isDone)
    {
        setDescription(description);
        setId(id);
        setIsId(isDone);
    }

    public String toString()
    {
        return "Id : " + id +
              "\nDescription" + description +
              "\nTask is done = " + isDone;
    }
}


public class ToDoList {
   public static void main(String[] args) {
    
   }   
}
