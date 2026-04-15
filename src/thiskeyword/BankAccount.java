package thiskeyword;

public class BankAccount {

    String accountHolder;
    double balance;

    BankAccount(String accountHolder, double balance){
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    void showBalance(){
        System.out.println("Account Holder: " + this.accountHolder);
        System.out.println("Balance: " + this.balance);
    }

    public static void main(String[] args){
        BankAccount b1 = new BankAccount("Chaitanya", 5000.0);
        b1.showBalance();
    }
}
