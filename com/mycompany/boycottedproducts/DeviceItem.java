
package com.mycompany.boycottedproducts;

public class DeviceItem extends Item {
    
    
    public DeviceItem( String name , String manufacturer){
    super( name , manufacturer);
    
}
    @Override
    public void printSpec(){
        System.out.println("Name of brand : "+getName()+"\n"+"Manufactured in : "+getManufacturer());
    }
    
    @Override
    public String suggestAlternative() {
        return "Look into independent Asian tech manufacturers !.";
    }
    
}
