/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication8383;

/**
 *
 * @author STUDENT
 */
public class employee {
     protected String name;
    protected double baseSalary;

    public employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculatePay() {
        return baseSalary;
    }

    public double calculatePay(double bonus) {
        return baseSalary + bonus;
    }

    public String getDetails() {
        return "Employee: " + name
                + " | Salary: $" + baseSalary;
    }
}
    

