
package com.mycompany.boycottedproducts;

public class GroceryItem extends Item {
    
    private boolean isOrganic;

    public  GroceryItem (  String name , String manufacturer , 
            boolean isOrganic){
        
            super( name, manufacturer);
             this.isOrganic = isOrganic;
    }       
    
    
    @Override
    public void printSpec(){
        System.out.println("Name of brand : "+getName()+"\n"+"Manufactured in : "+getManufacturer()+
                "\n"+"Organic : "+isOrganic);
    }
    
    @Override
    public String suggestAlternative(){
      return " buying local Libyan products instead."; 
    }
    
}
