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
public class JavaApplication8383 {
    
     public static void processEmployee(employee emp) {
        System.out.println(emp.getDetails());

        System.out.println("Pay with standard $500 corporate bonus: $"
                + emp.calculatePay(500));

        if (emp instanceof manager) {
            manager m = (manager) emp;
            System.out.println("Department: " + m.getDepartment());
        } else if (emp instanceof developer) {
            developer d = (developer) emp;
            System.out.println("Language: "
                    + d.getProgrammingLanguage());
        }

        System.out.println();
    }

   
    public static void main(String[] args) {
        // TODO code application logic here

    
        employee emp1 = new manager(
                "Mohammed", 85000, "IT Operations", 12000);

        employee emp2 = new developer(
                "Salma", 75000, "Java");

        employee emp3 = new developer(
                "Salma", 75000, "Java");

        processEmployee(emp1);
        processEmployee(emp2);

        System.out.println("emp2 == emp3: "
                + (emp2 == emp3));

        System.out.println("emp2.equals(emp3): "
                + emp2.equals(emp3));
    }
}

    
    

