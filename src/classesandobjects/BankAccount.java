package classesandobjects;

public class BankAccount {

    String accountHolder;
    double balance;

    void showBalance(){
        System.out.println("Name of the Account Holder: "+accountHolder);
        System.out.println("Total Account Balance: "+balance);
    }

    public static void main(String[] args){

        BankAccount b1 = new BankAccount();
        b1.accountHolder = "Chaitanya";
        b1.balance = 5000.0;
        b1.showBalance();
    }
}
