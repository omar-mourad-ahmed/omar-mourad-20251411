/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.assignment8;

/**
 *
 * @author msi
 */



public class Assignment8 {
    public static void main(String[] args) {
        Lecturer lecturer = new Lecturer(1, "Dr. Ahmed", 8000, "Computer Science", 3);
        AdministrativeEmployee admin = new AdministrativeEmployee(2, "Mona", 5000, "HR", 100);

        System.out.println("===== Lecturer Info =====");
        lecturer.displayInfo();
        System.out.println();
        System.out.println("===== Administrative Employee Info =====");
        admin.displayInfo();

        System.out.println("\n===== Salaries =====");
        System.out.println("Lecturer Salary: " + lecturer.calculateSalary() + " EGP");
        System.out.println("Admin Salary: " + admin.calculateSalary() + " EGP");

        System.out.println("\n===== Salaries With Bonus (500 EGP) =====");
        System.out.println("Lecturer Salary with bonus: " + lecturer.calculateSalary(500) + " EGP");
        System.out.println("Admin Salary with bonus: " + admin.calculateSalary(500) + " EGP");

        System.out.println("\n===== toString() =====");
        System.out.println(lecturer);
        System.out.println(admin);

        System.out.println("\n===== Polymorphism =====");
        Employee emp = new Lecturer(3, "Dr. Sara", 9000, "Networks", 2);
        System.out.println("Salary through Employee reference: " + emp.calculateSalary() + " EGP");
    }
}











}

  
    




