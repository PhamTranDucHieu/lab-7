/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication16;

/**
 *
 * @author Admin
 */
abstract class PaymentMethod
{
    protected String methodName;

    public PaymentMethod(String methodName)
    {
        this.methodName = methodName;
    }

    public abstract boolean pay(double amount);

    public void printReceipt(double amount)
    {
        System.out.println("BIEN LAI THANH TOAN");
        System.out.println("Phuong thuc: " + methodName);
        System.out.printf ("So tien    : %,.0f VND", amount);
        System.out.println("Thoi gian  : Thanh cong ngay " + new java.util.Date());
        System.out.println();
    }
}

class CashPayment extends PaymentMethod
{
    public CashPayment()
    {
        super("Tien mat");
    }

    @Override
    public boolean pay(double amount)
    {
        // Giả sử thanh toán tiền mặt luôn thành công
        System.out.println("Thanh toan tien mat thanh cong.");
        return true;
    }
}

class CreditCardPayment extends PaymentMethod
{
    public CreditCardPayment()
    {
        super("The tin dung");
    }

    @Override
    public boolean pay(double amount)
    {
        // Giả sử thành công nếu số tiền < 50 triệu
        if (amount <= 50000000)
        {
            System.out.println("Thanh toan the tin dung thanh cong.");
            return true;
        }
        else
        {
            System.out.println("Thanh toan the tin dung that bai: vuot han muc.");
            return false;
        }
    }
}

class EwalletPayment extends PaymentMethod
{
    public EwalletPayment()
    {
        super("Vi dien tu");
    }

    @Override
    public boolean pay(double amount)
    {
        // Giả sử thất bại nếu số tiền lẻ (ví dụ demo)
        if (amount % 1000 == 0)
        {
            System.out.println("Thanh toan vi dien tu thanh cong.");
            return true;
        }
        else
        {
            System.out.println("Thanh toan vi dien tu that bai: so du khong du.");
            return false;
        }
    }
}

public class Bai10
{
    public static void main(String[] args)
    {
        double amount = 12500000;  // số tiền cần thanh toán

        PaymentMethod[] methods =
        {
            new CashPayment(),
            new CreditCardPayment(),
            new EwalletPayment()
        };

        System.out.println("THUC HIEN THANH TOAN " + String.format("%,.0f", amount) + " VND");
        System.out.println();

        for (PaymentMethod pm : methods)
        {
            System.out.println("Phuong thuc: " + pm.methodName);
            boolean success = pm.pay(amount);

            if (success)
            {
                pm.printReceipt(amount);
            }
            else
            {
                System.out.println("Giao dich that bai.\n");
            }
        }
    }
}