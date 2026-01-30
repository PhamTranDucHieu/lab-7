/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication16;

/**
 *
 * @author Admin
 */
abstract class Staff
{
    protected String name;

    public Staff(String name)
    {
        this.name = name;
    }

    public abstract double getIncome();

    public void showIncome()
    {
        System.out.printf("%-25s : %12,.0f VND\n", name, getIncome());
    }
}

class OfficeStaff extends Staff
{
    private double fixedSalary;

    public OfficeStaff(String name, double fixedSalary)
    {
        super(name);
        this.fixedSalary = fixedSalary;
    }

    @Override
    public double getIncome()
    {
        return fixedSalary;
    }
}

class SalesStaff extends Staff
{
    private double baseSalary;
    private double sales;
    private double commissionRate; // ví dụ: 0.05 = 5%

    public SalesStaff(String name, double baseSalary, double sales, double commissionRate)
    {
        super(name);
        this.baseSalary      = baseSalary;
        this.sales           = sales;
        this.commissionRate  = commissionRate;
    }

    @Override
    public double getIncome()
    {
        double commission = sales * commissionRate;
        return baseSalary + commission;
    }

    // Phương thức phụ (không bắt buộc) để xem chi tiết
    public double getCommission()
    {
        return sales * commissionRate;
    }
}

public class Bai07
{
    public static void main(String[] args)
    {
        Staff[] employees =
        {
            new OfficeStaff("Nguyen Van Phan", 12000000),

            new OfficeStaff("Tran Thi Phan",   11500000),

            new SalesStaff("Le Van Phan",  8000000, 45000000, 0.06),

            new SalesStaff("Pham Thi Phan",7000000,  32000000, 0.05),

            new SalesStaff("Hoang Van Phan",8500000,  68000000, 0.07),

            new OfficeStaff("Vu Thi Phan",     13000000)
        };

        System.out.println("Danh sach thu nhap nhan vien");
        System.out.println();

        double totalIncome = 0;

        for (Staff emp : employees)
        {
            emp.showIncome();
            totalIncome += emp.getIncome();
        }

        System.out.printf("Tong thu nhap toan cong ty : %12,.0f VND", totalIncome);
   
        System.out.println("\nChi tiet nhan vien kinh doanh:");
        for (Staff emp : employees)
        {
            if (emp instanceof SalesStaff salesEmp)
            {
                System.out.printf("%-20s : Hoa hong %,12.0f VND\n",
                salesEmp.name, salesEmp.getCommission());
            }
        }
    }
}
