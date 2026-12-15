package dec12;

public class BankAccount {
    String owner;
    double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public BankAccount() {
    }

    void deposit(double amount){ // parameter
        balance = balance+amount;
        System.out.println("new balance " + balance + " after depositing " + amount);
    }

    void withdraw(double amount){
        balance = balance-amount;
        System.out.println("new bal is " + balance);
        System.out.println(owner);
    }

    double checkBalance(){
        String owner ;
        return   balance;
    }

}
