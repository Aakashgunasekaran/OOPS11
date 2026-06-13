package BASIC;

public class BankAccount {
    private double balance;
    public BankAccount(double balance)
    {
        if(balance <0)
        {
            throw new IllegalArgumentException("Balance must be greater than 0!");

        }
        this.balance =  balance;
    }
    public void deposit(double amount)
    {
        if(amount <= 0)
        {
            System.out.println("Amount should be greater than 0!");

        }
        balance += amount;
    }
    public  void withdrawal(double amount)
    {
        if(amount <= 0)
        {
            System.out.println("Amount should be greater than 0!");

        }
        if(amount <= balance)
        {
            System.out.println("Amount should be less than balance");
        }
        balance-=amount;
    }
    public double getBalance()
    {
        return Math.round(balance * 100.0) / 100.0;

    }
}
