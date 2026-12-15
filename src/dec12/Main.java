package dec12;

public class Main {

    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        BankAccount account1 = new BankAccount("Ram",5600.0);
//        account.owner = "Ram";
//        account.balance = 1000.0;

        account.deposit(500); // argument
        account.withdraw(100);

        double checkedBalance = account.checkBalance();

        System.out.println(account.owner);
    }
}
