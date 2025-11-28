import java.util.Scanner;
public class BankAccount {
    private int accountID;
    private int balance;

    public BankAccount(){
        balance=0;
        accountID=0;
    }

    public int getID(){
        return accountID;
    
    }
    public int getBalance(){
        return balance;
    } 
    public void setID(int val){
        accountID=val;
    }
    public void setBalance(int val){
        balance=val;
    }
        /*deposit method that increases the balance if the amount of money deposited is greater
    than zero.
    ● withdraw method that decreases the balance if the account has enough money,
    otherwise ask customers if they want to go into borrowing, and if they say yes, reduce
    their balance to negative, if not, display a warning message “Insufficient balance!”
    ● accountDetails method displays current information about the account; balance and
    accountID.
    ● Since this is a continuous application, the program should terminate only if the
    customer wants to quit. You can use the following template to create a menu for
    banking operations:
    */


    public void deposit(int amount){
        if (amount>0) {
            System.out.println("Money deposited.");
            balance+=amount;
        }
        else{
            System.out.println("Cannot deposit a non positive number");
        }
    }

    public void accountDetails(){
        System.out.println("------------------------");
        System.out.println("Your ID : "+accountID);
        System.out.println("Your Balance : "+balance);
        System.out.println("------------------------");


    }

    public void withdraw(int amount){
        amount=Math.abs(amount);

        if (balance>=amount) {
            balance-=amount;
            System.out.println("Withdraw succesfull.");

        }else{
            Scanner sc=new Scanner(System.in);
            while (true) { 
                
                System.out.println("Insufficent balance! Go to debt?");
                System.out.println("1-Yes  -  2-No");
                int choice=sc.nextInt();
                if (choice == 1) {
                    System.out.println("Withdraw succesful.");
                    balance-=amount;
                    //sc.close();
                    break;


                }
                else if (choice==2) {
                    System.out.println("Withdraw has not occured.");
                    //sc.close();
                    break;
                    
                }
                else{
                    System.out.println("Try again with a correct input.");
                }
            }
     
        }

    }

    public void mainMenu(){
        
        System.out.println("------MENU-----");
        while (true) { 
            Scanner sc=new Scanner(System.in);
            boolean exit=false;
            System.out.println(" 1  Deposit\r\n" + //
                                " 2  Withdraw\r\n" + //
                                " 3  Account Details\r\n" + //
                                " 4  Exit");
            System.out.println("İnput one value to proceed.");
            int choice=sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter deposit amount.");
                    int amount1=sc.nextInt();
                    deposit(amount1);
                    break; 
                    
                case 2:
                    System.out.println("Enter withdraw amount.");
                    int amount2=sc.nextInt();
                    withdraw(amount2);
                    break;        
                        
                case 3:
                      accountDetails();
                      break;
                
                case 4:
                    System.out.println("Bye.");
                    exit=true;
                    //sc.close();
                    break;
                
                default:
                    System.out.println("Please Input a valid integer.");
            }
            if (exit) {
                System.out.println("Exiting..");
                break;
            }
        }
    }

}
