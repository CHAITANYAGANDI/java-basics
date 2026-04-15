package encapsulation;

public class BankAccount {

    private String accountHolder;
    private double balance;

    public void setAccountHolder(String accountHolder){

        this.accountHolder = accountHolder;
    }

    public void setBalance(double balance){

        if(balance>=0){

            this.balance = balance;
        }

        else{
            System.out.println("Invalid Balance");;
        }
    }

    public String getAccountHolder(){

        return accountHolder;
    }

    public double getBalance(){
        return balance;

    }

    public static void main(String[] args){

        BankAccount b1 = new BankAccount();

        b1.setAccountHolder("Chaitanya");
        b1.setBalance(-1.0);
        System.out.println("Account Holder Name: "+b1.getAccountHolder());
        System.out.println("Account Balance: "+b1.getBalance());
    }
}
