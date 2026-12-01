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
public class bicycle extends vehicle{
    private boolean hasbasket;
    
    public bicycle(String brand,boolean hasbasket){
        super(brand);
        this.hasbasket=hasbasket;
        
    }
    public boolean ishasbasket(){
        return hasbasket;
    }
    @Override
    public String getSpecs(){
        return "bicycle brand:"+brand;
    }
    
    
    
    
    
}
