/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication109109;

/**
 *
 * @author STUDENT
 */
public class JavaApplication109109 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Student s1=new Student(1,"Ali");
         Student s2=new Student(2,"Omar");
          Student s3=new Student(3,"Ahmed");
           Student s4=new Student(4,"Mohamed");
           
           s1.displayInfo();
           s2.displayInfo();
           s3.displayInfo();
           s4.displayInfo();
           
           System.out.println("Total: "+Student.getStudentCount());
        
    
    }
    
}
