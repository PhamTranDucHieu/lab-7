/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication16;

/**
 *
 * @author ADMIN
 */
public abstract class Shape {
    protected String name;

    public Shape(String name) {
        this.name = name;
    }
    public abstract double area();
    public void display() {
        System.out.println("Ten hinh: " + name);
        System.out.println("Dien tich: " + area());
    }
}