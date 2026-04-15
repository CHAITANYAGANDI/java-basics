package constructors;

public class BankAccount {
    String accountHolder;
    double balance;

    BankAccount(String a, double b){
        accountHolder = a;
        balance = b;
    }

    void showBalance(){
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args){
        BankAccount b1 = new BankAccount("Chaitanya", 5000.0);
        b1.showBalance();
    }
}