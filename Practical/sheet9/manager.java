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
public class manager extends employee {
    private String department;
    private double bonus;

    public manager(String name, double baseSalary,
                   String department, double bonus) {
        super(name, baseSalary);
        this.department = department;
        this.bonus = bonus;
    }

    @Override
    public double calculatePay() {
        return baseSalary + bonus;
    }

    @Override
    public String getDetails() {
        return "Manager: " + name
                + " | Dept: " + department
                + " | Total Pay: $" + calculatePay();
    }

    public String getDepartment() {
        return department;
    }
    
}
