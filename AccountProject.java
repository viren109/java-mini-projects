import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.*;;

class Account implements Serializable
{
    private String accNo;
    private String name;
    private double balance;

    public String getAccNo() {  return accNo;}
    public void setAccNo(String AccNo) { this.accNo = AccNo; }
    public String getName() { return name;}
    public void setName(String name){  this.name = name;}
    public double getBalance() { return balance;}
    public void setBalance(double balance) { this.balance = balance;}
    public Account() {};

    public Account(String AccNo, String name, double balance)
    {
        this.accNo = AccNo;
        this.name = name;
        this.balance = balance;
    }

    @Override 
    public String toString()
    {
        return "Account Number : " + accNo +
               "\nName : " + name +
               "\nBalance : " + balance;
    }
}

public class AccountProject 
{
    public static void main(String[] args) 
    {
        HashMap <String, Account> accountStorage = new HashMap<>();
        try 
        {
            FileInputStream fis =new FileInputStream("C:/Users/HP/OneDrive - Sheridan College/Desktop/coding/java/Oops/Collection framework/ArrayList/BankAccounts.txt");
            ObjectInputStream ois = new ObjectInputStream(fis);
           int count = ois.readInt();
           for(int i = 0; i<count; i++)
           {
               Account acc = (Account)ois.readObject();
               System.out.println(acc);
               accountStorage.put(acc.getAccNo(), acc);
           }
           ois.close();;
           fis.close();

        }
        catch(Exception e)
        {
           System.out.println(e);
        }
        System.out.println("1. Create Account\n2. Delete Account\n3. View Account\n4. View Your Account\n5. Save Account\n6. Exitj");
      
        Scanner sc = new Scanner(System.in);
        while (true) {
        {
          System.out.println("Choose the option from 1 to 6 :");  
          int a = sc.nextInt();
          sc.nextLine();
         if(a == 1)
         {
            try
            {
            System.out.println("Enter Account Number : ");
            String accNo = sc.nextLine();
            System.out.println("Enter Your Name : ");
            String name = sc.nextLine();
            System.out.println("Enter balance you want start with : ");
            double balance = sc.nextDouble();
            accountStorage.put(accNo, new Account(accNo, name, balance));
            }
            catch(Exception e)
            {
              System.out.println("Try entring a valid format");
            }
           
         }
         else if(a == 2)
         {
            System.out.println("Enter Your Account Number : ");
            String accNo = sc.nextLine();
            accountStorage.remove(accNo);
            System.out.println(accNo +"removed");
         }
         else if(a == 3)
         {
            System.out.println("Enter Your Account Number : ");
            String accNo = sc.nextLine();
            System.out.println(accountStorage.get(accNo));
         }
         else if(a == 4)
         {
            Iterator<Account>it = accountStorage.values().iterator();
            while (it.hasNext()) {
                Account acc = it.next();
                System.out.println(acc);
                System.out.println();
            }
         }
         else if(a == 5)
         {
            try{
             FileOutputStream fos = new FileOutputStream("BankAccounts.txt");
             ObjectOutputStream oos = new ObjectOutputStream(fos);
              oos.writeInt(accountStorage.size());
             for (Account acc : accountStorage.values()) {
                 oos.writeObject(acc);
              }
             fos.close();
             oos.close();
            }
            catch(Exception e)
            {
                System.out.println(e);
            }     
         }
         else if(a==6)
         {
            System.out.println("Thank You");
            System.exit(0);
         }
         else{
            System.out.println("enter again");
         }
        }  
    }
    }
}
