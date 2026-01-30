/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication16;

/**
 *
 * @author Admin
 */
abstract class GeometricObject
{
    public abstract double getArea();

    public abstract double getPerimeter();

    public void show()
    {
        System.out.printf("Dien tich   : %10.2f", getArea());
        System.out.printf("Chu vi      : %10.2f", getPerimeter());
    }
}

class Rectangle extends GeometricObject
{
    private double width;
    private double height;

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public Rectangle(double width, double height)
    {
        this.width  = width;
        this.height = height;
    }

    @Override
    public double getArea()
    {
        return width * height;
    }

    @Override
    public double getPerimeter()
    {
        return 2 * (width + height);
    }

    @Override
    public String toString()
    {
        return String.format("Hinh chu nhat (%.1f x %.1f)", width, height);
    }
}

class Square extends GeometricObject
{
    private final double side;

    public Square(double side)
    {
        this.side = side;
    }

    @Override
    public double getArea()
    {
        return side * side;
    }

    @Override
    public double getPerimeter()
    {
        return 4 * side;
    }

    @Override
    public String toString()
    {
        return String.format("Hinh vuong (canh %.1f)", side);
    }
}

class Circle extends GeometricObject
{
    private final double radius;

    public Circle(double radius)
    {
        this.radius = radius;
    }

    @Override
    public double getArea()
    {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter()
    {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString()
    {
        return String.format("Hinh tron (ban kinh %.1f)", radius);
    }
}

public class Bai08
{
    @SuppressWarnings("empty-statement")
    public static void main(String[] args)
    {
        GeometricObject[] shapes =
        {
            new Rectangle(6.0, 4.0),
            new Rectangle(10.0, 3.5),
            new Square(5.0),
            new Square(7.2),
            new Circle(4.0),
            new Circle(6.5)
        };

        System.out.println("DANH SACH CAC HINH HOC");
        System.out.println();

        int i = 1;

        for (GeometricObject shape : shapes)
        {
            System.out.printf("Hinh %d: %s", i, shape.toString());
            shape.show();
            i++;
        }

        System.out.println("Ghi chu kiem tra cong thuc:");;
        System.out.println("- Hinh chu nhat: S = a × b,    P = 2(a + b)");
        System.out.println("- Hinh vuong:    S = a²,       P = 4a");
        System.out.println("- Hinh tron:     S = πr²,      P = 2πr");
        System.out.println("Ket qua in ra da duoc tinh toan chinh xac.");
    }
}
