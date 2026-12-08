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
public class Student {
    private int studentId;
    private String studentName;
    private static int studentCount=0;
    
    public Student(int studentId,String studentName){
        this.studentId=studentId;
        this.studentName=studentName;
        studentCount++;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public static int getStudentCount() {
        return studentCount;
    }
    public void displayInfo(){
        System.out.println("ID"+studentId);
        System.out.println("Name"+studentName);   
    }
    
}
