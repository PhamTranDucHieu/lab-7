/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication16;

/**
 *
 * @author Admin
 */
abstract class Transport
{
    protected String name;

    public Transport(String name)
    {
        this.name = name;
    }

    public abstract double calculateCost(double distance);

    public abstract int getCapacity();

    public void showInfo(double distance)
    {
        double cost = calculateCost(distance);
        int cap = getCapacity();

        System.out.printf("%-18s | Suc chua: %3d nguoi | Chi phi: %10.0f VND\n",
        name, cap, cost);
    }
}

class Bus extends Transport
{
    public Bus()
    {
        super("Xe bus");
    }

    @Override
    public double calculateCost(double distance)
    {
        // Gia ve xe bus: 5000 VND / 10km
        return 500 * Math.ceil(distance / 10.0);
    }

    @Override
    public int getCapacity()
    {
        return 45;
    }
}

class Taxi extends Transport
{
    public Taxi()
    {
        super("Taxi");
    }

    @Override
    public double calculateCost(double distance)
    {
        // Mo cua 15000 + 12000 VND / km
        return 15000 + 12000 * distance;
    }

    @Override
    public int getCapacity()
    {
        return 4;
    }
}

class Train extends Transport
{
    public Train()
    {
        super("Tau hoa");
    }

    @Override
    public double calculateCost(double distance)
    {
        // Gia ve tau: 300 VND / km (gia trung binh)
        return 300 * distance;
    }

    @Override
    public int getCapacity()
    {
        return 400;
    }
}

public class Bai09
{
    @SuppressWarnings("null")
    public static void main(String[] args)
    {
        double distance = 120.0;  // km

        Transport[] transports =
        {
            new Bus(),
            new Taxi(),
            new Train()
        };

        System.out.println("So sanh chi phi van chuyen cho quang duong " + distance + " km");
        System.out.println("============================================================");
        System.out.println();

        Transport cheapest = null;
        double minCost = Double.MAX_VALUE;

        for (Transport t : transports)
        {
            t.showInfo(distance);

            double cost = t.calculateCost(distance);
            if (cost < minCost)
            {
                minCost = cost;
                cheapest = t;
            }
        }

        System.out.println("\nKet qua:");
        System.out.println("Phuong tien re nhat: " + cheapest.name);
        System.out.printf("Chi phi: %,.0f VND\n", minCost);
        System.out.printf("Suc chua: %d nguoi\n", cheapest.getCapacity());
    }
}
