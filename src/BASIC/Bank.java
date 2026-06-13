package BASIC;

public class Bank{
    public static void main(String[] args)
    {
        BankAccount account = new BankAccount(1000.0);
        account.deposit(4000);
        account.withdrawal(320.6);
        System.out.println("Balance:"+account.getBalance());
    }
}
