/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication16;

/**
 *
 * @author ADMIN
 */
public class MainEmployee {
    public static void main(String[] args) {

        Employee e1 = new FullTimeEmployee("FT01", "Nguyen Huu Tuan", 15000000);
        Employee e2 = new PartTimeEmployee("PT01", "Tran Hong Hanh", 80, 50000);

        // hien thi thong tin
        e1.showInfo();
        e2.showInfo();

        // so sanh luongS
        if (e1.calculateSalary() > e2.calculateSalary()) {
            System.out.println("Nhan vien toan thoi gian co luong cao hon");
        } else if (e1.calculateSalary() < e2.calculateSalary()) {
            System.out.println("Nhan vien ban thoi gian co luong cao hon");
        } else {
            System.out.println("Hai nhan vien co luong bang nhau");
        }
    }
}
