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
public class omer11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Employee e=new Manager("Ahmed",5000,"IT");
        
        e.displayInfo();
        
        if(e instanceof Manager){
            Manager m=(Manager) e;
            
            System.out.println("Department:"+m.getDepartment());
        }
    }
    
}
