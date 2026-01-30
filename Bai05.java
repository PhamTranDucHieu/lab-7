/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication16;

/**
 *
 * @author Admin
 */
abstract class BankAccount
{
    protected String accountNumber;
    protected double balance;

    public BankAccount(String accountNumber, double initialBalance)
    {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public abstract double calculateInterest();

    public void deposit(double amount)
    {
        if (amount > 0)
        {
            balance += amount;
            System.out.printf("Nap %.2f VND thanh cong. So du moi: %.2f VND", amount, balance);
        }
        else
        {
            System.out.println("So tien nap phai lon hon 0!");
        }
    }

    public void withdraw(double amount)
    {
        if (amount <= 0)
        {
            System.out.println("So tien rut phai lon hon 0!");
        }
        else if (amount > balance)
        {
            System.out.println("So du khong du de rut!");
            System.out.printf("So du hien tai: %.2f VND", balance);
        }
        else
        {
            balance -= amount;
            System.out.printf("Rut %.2f VND thanh cong. So du moi: %.2f VND", amount, balance);
        }
    }

    public void showBalance()
    {
        System.out.printf("Tai khoan: %s | So du hien tai: %.2f VND", accountNumber, balance);
    }

    public void showInterest()
    {
        double interest = calculateInterest();
        System.out.printf("Tien lai du kien: %.2f VND", interest);
    }
}

class SavingAccount extends BankAccount
{
    private static final double INTEREST_RATE = 0.06; // 6%/nam

    public SavingAccount(String accountNumber, double initialBalance)
    {
        super(accountNumber, initialBalance);
    }

    @Override
    public double calculateInterest()
    {
        // Gia su lai tinh cho 1 nam
        return balance * INTEREST_RATE;
    }
}

class CheckingAccount extends BankAccount
{
    private static final double INTEREST_RATE = 0.001; // 0.1%/nam - rat thap

    public CheckingAccount(String accountNumber, double initialBalance)
    {
        super(accountNumber, initialBalance);
    }

    @Override
    public double calculateInterest()
    {
        return balance * INTEREST_RATE;
    }
}

public class Bai05
{
    public static void main(String[] args)
    {
        System.out.println("MO Tai Khoan Ngan ");

        BankAccount tk1 = new SavingAccount("SA123456", 15000000);
        BankAccount tk2 = new CheckingAccount("CA789012", 5000000);

        System.out.println("Tai khoan 1 - Tiet kiem:");
        tk1.showBalance();
        tk1.showInterest();
        System.out.println();

        System.out.println("Tai khoan 2 - Thanh toan:");
        tk2.showBalance();
        tk2.showInterest();
        
        System.out.println("Thao tac voi tai khoan tiet kiem (SA123456):");
        tk1.deposit(5000000);
        tk1.withdraw(3000000);
        tk1.withdraw(20000000); 
        tk1.showInterest();
        tk1.showBalance();
        System.out.println();

        System.out.println("Thao tac voi tai khoan thanh toan (CA789012):");
        tk2.deposit(10000000);
        tk2.withdraw(4000000);
        tk2.showInterest();
        tk2.showBalance();

    }
}
