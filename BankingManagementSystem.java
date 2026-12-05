package Projects.Day8;


import java.util.Scanner;

public class BankingManagementSystem {
    private String accountHolderName;
    private String accountNumber;
    private double balance;
    Scanner sc=new Scanner(System.in);

    BankingManagementSystem(String accountHolderName, String accountNumber, double balance ){
        this.accountHolderName=accountHolderName;
        this.accountNumber=accountNumber;

        if (balance>=0){
            this.balance=balance;
        }



    }

    public double getBalance() {
        return balance;
    }

    void checkBalance(){
        System.out.println("Enter AccountHolderNumber : ");
        String number=sc.nextLine();
        if(number.equals(accountNumber)){
            System.out.println("Current Balance :"+getBalance());
        }else{
            System.out.println("Incorrect account number!");
        }

    }
    void deposit(double amount){
        if (amount>0){
            this.balance+=amount;
            System.out.println("Deposit successful!");
            System.out.println("Updated balance :"+getBalance());
        }
        else {
            System.out.println("Invalid deposit");
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient balance: " + getBalance());
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful!");
            System.out.println("Updated balance: " + getBalance());
        }
    }





    public static void main(String[] args) {
        BankingManagementSystem a=new BankingManagementSystem("ss","123456",500);


        while (true){
            System.out.println("Welcome to the Bank of Java");
            System.out.println("1.Check Balance");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Exit");
            System.out.println("Enter an option :");

            int option=a.sc.nextInt();
            a.sc.nextLine();

                switch (option){
                    case 1->a.checkBalance();
                    case 2->{
                        System.out.println("Enter deposit amount :");
                        double amount=a.sc.nextDouble();
                        a.deposit(amount);
                    }
                    case 3->{
                        System.out.println("Enter withdraw amount :");
                        double amount=a.sc.nextDouble();
                        a.withdraw(amount);
                    }
                    case 4->{
                        System.out.println("Thank you ");
                        System.exit(0);
                    }
                }



        }

    }
}
