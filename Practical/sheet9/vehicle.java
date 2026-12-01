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
public class vehicle {
    protected String brand;
    
    public vehicle (String brand){
        this.brand=brand;
    }
    protected String getSpecs(){
        return "brand:"+brand;
    }
    
}
