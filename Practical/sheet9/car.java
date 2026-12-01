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
public class car extends vehicle{
    
    private int numDoors;
    
    public car(String brand,int numDoors){
        super(brand);
        this.numDoors=numDoors;
    }
    @Override
    public String getSpecs(){
        return "car brand:"+brand;
    }
    public int getnumDoors(){
        return numDoors;
    }
    @Override
    public boolean equals(Object o){
        if(o instanceof car){
            car c=(car) o ;
            return brand.equals(c.brand)&&numDoors==c.numDoors;
        }
        return false;
    }
    @Override
    public int hashCode(){
        return java.util.Objects.hash(brand, numDoors);
    }
    
}
