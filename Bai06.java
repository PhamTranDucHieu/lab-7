/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication16;

/**
 *
 * @author Admin
 */
abstract class Device
{
    protected String deviceName;

    public Device(String deviceName)
    {
        this.deviceName = deviceName;
    }

    public abstract double powerConsumption();

    public void showPower()
    {
        System.out.printf("%-20s : %.0f W", deviceName, powerConsumption());
    }
}

class Laptop extends Device
{
    public Laptop(String deviceName)
    {
        super(deviceName);
    }

    @Override
    public double powerConsumption()
    {
        return 65; 
    }
}

class AirConditioner extends Device
{
    public AirConditioner(String deviceName)
    {
        super(deviceName);
    }

    @Override
    public double powerConsumption()
    {
        return 1200;  
    }
}

class Television extends Device
{
    public Television(String deviceName)
    {
        super(deviceName);
    }

    @Override
    public double powerConsumption()
    {
        return 120;  
    }
}

public class Bai06
{
    public static void main(String[] args)
    {
        Device[] devices =
        {
            new Laptop("Laptop Dell XPS"),
            new AirConditioner("May lanh Daikin 1HP"),
            new Television("TV Samsung 55 inch"),
            new Laptop("MacBook Pro 16"),
            new Television("TV LG OLED 65 inch")
        };

        System.out.println("Cong suat tieu thu cua cac thiet bi");
        System.out.println();

        double maxPower = 0;
        String maxDevice = "";

        for (Device d : devices)
        {
            d.showPower();

            double p = d.powerConsumption();
            if (p > maxPower)
            {
                maxPower = p;
                maxDevice = d.deviceName;
            }
        }

        System.out.println("Ket qua so sanh:");
        System.out.printf("Thiet bi tieu thu dien nhieu nhat:\n");
        System.out.printf("%s - %.0f W", maxDevice, maxPower);
    }
}
