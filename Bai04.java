/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication16;

/**
 *
 * @author Admin
 */
abstract class Animal
{
    protected String name;

    public Animal(String name)
    {
        this.name = name;
    }

    public abstract void makeSound();
    public abstract void move();
    public void show()
    {
        System.out.println("Ten dong vat : " + name);
        System.out.print  ("Tieng keu    : ");
        makeSound();
        System.out.print  ("Di chuyen    : ");
        move();
        System.out.println();
    }
}

class Dog extends Animal
{
    public Dog(String name)
    {
        super(name);
    }

    @Override
    public void makeSound()
    {
        System.out.println("gau gau gau!");
    }

    @Override
    public void move()
    {
        System.out.println("chay nhanh bang bon chan.");
    }
}

class Cat extends Animal
{
    public Cat(String name)
    {
        super(name);
    }

    @Override
    public void makeSound()
    {
        System.out.println("meo meo meo");
    }

    @Override
    public void move()
    {
        System.out.println("di nhe nhang, tung buoc.");
    }
}

class Bird extends Animal
{
    public Bird(String name)
    {
        super(name);
    }

    @Override
    public void makeSound()
    {
        System.out.println("chiu chiu chiu ~");
    }

    @Override
    public void move()
    {
        System.out.println("bay tren troi.");
    }
}

public class Bai04
{
    public static void main(String[] args)
    {
        Animal[] animals = new Animal[3];

        animals[0] = new Dog("Cho ta");
        animals[1] = new Cat("Meo tam the");
        animals[2] = new Bird("Chim se");

        System.out.println("CAC LOAI DONG VAT");
        System.out.println();
        for (Animal a : animals)
        {
            a.show();
        }  
        System.out.println("- Moi loai dong vat co tieng keu va cach di chuyen khac nhau.");
        System.out.println("- Day la vi du ve tinh da hinh (polymorphism) trong ke thua.");
    }
}