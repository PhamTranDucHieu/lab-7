/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication16;

/**
 *
 * @author ADMIN
 */
abstract class Vehicle {
    protected String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }
    public abstract int getMaxSpeed();

    public void showInfo() {
        System.out.println("Hang xe: " + brand);
        System.out.println("Toc do toi da: " + getMaxSpeed() + " km/h");
    }
}
class Car extends Vehicle {

    public Car(String brand) {
        super(brand);
    }

    @Override
    public int getMaxSpeed() {
        return 180;
    }
}

class Motorbike extends Vehicle {

    public Motorbike(String brand) {
        super(brand);
    }

    @Override
    public int getMaxSpeed() {
        return 120;
    }
}
