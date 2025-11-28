

public class BankDemo {

    
    public static void main(String[] args) {
        
        BankAccount broke= new BankAccount();  // id1
        BankAccount notBroke= new BankAccount(); // id2

        broke.setID(1);
        notBroke.setID(2);


        broke.mainMenu();

        broke.accountDetails();
        
        System.out.println("----------------------------");
        System.out.println("----------------------------");
        System.out.println("CHANGED ACCOUNT!!!!!!!!!!!");
        System.out.println("----------------------------");
        System.out.println("----------------------------");

        notBroke.mainMenu();

        notBroke.accountDetails();

    }
}
