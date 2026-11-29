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
public class Manager extends Employee {
    private String department;
    
    public Manager(String name,double Salary,String department){
        super(name,Salary);
        this.department=department;
    }
    @Override
    public void displayInfo(){
        System.out.println("name:"+name);
        System.out.println("SalaryL:"+Salary);
    }
    public String getDepartment(){
        return department;
    }
    
}
