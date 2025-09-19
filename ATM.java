import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

interface ATMOperations{
    void checkBalance();
    void deposit(int pin);
    void withDraw();
    void changePin(int pin);
    void accountInfo();

}

class ATMException extends Exception{
    public ATMException(String msg){
        super(msg);
    }
}

class ATM_Model{
    static Random random=new Random();
    private int pin;
    private String name;
    private double balance;

    public ATM_Model(String name, double balance) {
        this.pin = random.nextInt(1001,9999);
        this.name = name;
        this.balance = balance;
    }

    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "ATM_Model [name=" + name + ", pin=" + pin + ", balance=" + balance + "]";
    }


    
        
}


public class ATM implements ATMOperations{
    static Scanner sc=new Scanner(System.in);
    static ArrayList<ATM_Model>customers=new ArrayList<>();

    @Override
    public void checkBalance() {
        System.out.print("Enter your pin : ");
        int pin=sc.nextInt(); sc.nextLine();
        try {

            if (pin<1000 || pin>=9999){
                throw new ATMException("Wrong pin entered");
            }
            for (ATM_Model a:customers){
                if (a.getPin()==pin){
                    System.out.println(a.getName()+" your balance is : "+a.getBalance());
                    return;
                }
            }

        }catch (ATMException e){
            System.out.println(e.getMessage());
        }


        System.out.println("Wrong pin entered");

    }

    @Override
    public void deposit(int pin) {
        System.out.print("Enter amount to deposit :");
        double amount=sc.nextDouble();
        try {
            if (amount<=0){
                throw new ATMException("Amount should be greater than 0");
            }
            for (ATM_Model a:customers){
                if (a.getPin()==pin){
                    double balance=a.getBalance();
                    a.setBalance(balance+amount);
                }
            }
        }catch (ATMException e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println(amount+" deposited successfully...");
        }




    }

    @Override
    public void withDraw() {
        System.out.print("Enter your pin : ");
        int pin=sc.nextInt(); sc.nextLine();
    
        try {
             if (pin<1000 || pin>=9999){
                throw new ATMException("Wrong pin entered...");
            }
            
            for (ATM_Model a:customers){
                if (a.getPin()==pin){
                    System.out.print("Enter amount to withdraw : ");
                    double amount=sc.nextDouble();
                    double balance=a.getBalance();
                    if (amount>balance){
                        throw new ATMException("Insufficient balance");
             
                    }

                    balance-=amount;
                    a.setBalance(balance);

                    System.out.println(amount+" withdraw successfully");
                    System.out.println(a.getName()+" your current balance is : "+a.getBalance());
                    return;
                }
            }

        }catch (ATMException e){
            System.out.println(e.getMessage());
        }

        
    }

    @Override
    public void changePin(int pin) {
        System.out.print("You want to change pin : (Y/N)");
        String choice=sc.nextLine();
        if (choice.equalsIgnoreCase("Y")){
            System.out.print("Enter pin (PIN should be greater than 1000 and less than 9999):");
            try{
                int newPin=sc.nextInt();
                if (newPin<=1000 || newPin>9999){
                    throw new ATMException("PIN should be greater than 1000 and less than 9999");
                }
                for (ATM_Model a:customers){
                    if (a.getPin()==pin && a.getPin()!=newPin){
                        a.setPin(newPin);
                        System.out.println("PIN changed successfully");
                        return;
                    }
                }
            }catch (ATMException e){
                System.out.println(e.getMessage());
                return;
            }

        }
        System.out.println("Wrong pin or PIN already taken by another user");


    }

    @Override
    public void accountInfo() {
        System.out.print("Enter your pin :");
        int pin=sc.nextInt();sc.nextLine();
        for (ATM_Model a:customers){
            if (a.getPin()==pin){
                System.out.println(a);
                return;
            }
        }
        System.out.println("Account holder does not exit");
    }

    public static void main(String[] args) {
        System.out.println(".....Welcome to JAVA ATM.....");
        int pin=0;
        do {
            System.out.println("1.Existing user : ");
            System.out.println("2.New user : ");
            System.out.print("Choice : ");
            int choice=sc.nextInt(); sc.nextLine();
            if (choice==1){
                System.out.println("Enter your PIN");
                pin=sc.nextInt();
                for (ATM_Model a:customers){
                    if (a.getPin()==pin){
                        existingUser(pin);
                        return;
                    }
                }
                System.out.println("User does not exist");
            } else if (choice==2) {
                newUser();
            }else{
                System.out.println("Wrong input");
            }


        }while (pin!=3);
    }

    public static void existingUser(int pin){
        ATM atm=new ATM();
        int choice=0;
        do{
            System.out.println("----------------");
            System.out.println("1.Check Balance");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Change pin");
            System.out.println("5.Account information");
            System.out.println("6.Exit");
            System.out.println("----------------");
            System.out.print("Choice : ");
            choice=sc.nextInt(); sc.nextLine();
            switch (choice){
                case 1-> atm.checkBalance();
                case 2-> atm.deposit(pin);
                case 3-> atm.withDraw();
                case 4-> atm.changePin(pin);
                case 5-> atm.accountInfo();
                default->
                    System.out.println("Incorrect input");

            }
        }while (choice!=6);

    }


    public static void newUser(){

        System.out.print("You want to create account in JAVA ATM : (Y/N) :");
        String ch=sc.nextLine();
        if (ch.equalsIgnoreCase("Y")){
            System.out.println("Enter your name");
            String name=sc.nextLine();
            System.out.println("Enter amount to deposit : ");
            double deposit=sc.nextDouble();

            ATM_Model atm=new ATM_Model(name,deposit);
            customers.add(atm);

            System.out.println("Account created successfully");
            System.out.println("Your PIN is : "+atm.getPin());


        }else if (ch.equalsIgnoreCase("N")){
            return;
        }else{
            System.out.println("Press only yes(Y) or No(N) :");
        }

    }
}
