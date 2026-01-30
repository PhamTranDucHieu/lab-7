/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication16;

/**
 *
 * @author ADMIN
 */
import java.util.ArrayList;
public class Mainb1 {
        public static void main(String[] args) {

        Shape r1 = new Rectangle("Hinh chu nhat 1", 4, 5);
        Shape r2 = new Rectangle("Hinh chu nhat 2", 3, 6);
        Shape c1 = new Circle("Hinh tron", 3);

        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(r1);
        shapes.add(r2);
        shapes.add(c1);
        for (Shape s : shapes) {
            s.display();
        }
    }
}


