/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.assignment7;

import java.util.Scanner;

/**
 *
 * @author msi
 */
public class assigment7q2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of employees: ");
        int n = input.nextInt();
        input.nextLine();

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEmployee " + (i + 1) + ":");
            System.out.print("Name: ");
            String name = input.nextLine();
            System.out.print("ID: ");
            int id = input.nextInt();
            System.out.print("Salary: ");
            double salary = input.nextDouble();
            input.nextLine();

            employees[i] = new Employee(name, id, salary);
        }

        System.out.print("\nWhich employee (1-" + n + ") gets a raise? ");
        int index = input.nextInt() - 1;
        System.out.print("Raise percentage: ");
        double percentage = input.nextDouble();

        if (index >= 0 && index < n) {
            employees[index].increaseSalary(percentage);
        } else {
            System.out.println("Invalid employee number.");
        }

        System.out.println("\n--- Employees Information ---");
        for (Employee e : employees) {
            System.out.println("Name: " + e.getEmployeeName()
                    + " | ID: " + e.getEmployeeID()
                    + " | Salary: " + e.getSalary()
                    + " | Salary > 10000? " + (e.isHighSalary() ? "Yes" : "No"));
        }

        input.close();
    }
    
}
