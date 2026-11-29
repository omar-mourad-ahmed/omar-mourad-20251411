/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication177777777777;

/**
 *
 * @author Student
 */
public abstract class Employee {
    protected String name;
    protected double Salary;
    
    public Employee (String name,double Salary){
        this.name=name;
        this.Salary=Salary;
    }
    protected abstract void displayInfo();
}
