/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication8282;

/**
 *
 * @author STUDENT
 */
public class JavaApplication8282 {

     public static void inspectvehicle(vehicle v){
             System.out.println(v.getSpecs());
             
             if(v instanceof car){
                 car c=(car)v;
                 System.out.println("Doors:"+c.getnumDoors());
             }
             else if (v instanceof bicycle){
                 bicycle b=(bicycle)v;
                 System.out.println("basket:"+b.ishasbasket());
             }
             else{
                 System.out.println("Unknown vehicle:");
             }
         }

      
    
    public static void main(String[] args) {

     car c1=new car("BMW",4);
     car c2=new car("BMW",4);
     bicycle b =new bicycle("Giant",true);

     inspectvehicle(c1);
     inspectvehicle(b);

     System.out.println(c1==c2);
      System.out.println(c1.equals(c2));


}
    

}