
package com.mycompany.boycottedproducts;

public abstract class Item implements Investigatable{
    
  
   protected String name;
    protected String manufacturer;

     public Item( String name, String manufacturer) {
      //  this.barcode = barcode;
        this.name = name;
        this.manufacturer = manufacturer;
    }


    public String getName() {
        return name;
    }

    public String getManufacturer() {
        return manufacturer;
    }
     
     public abstract void printSpec();
     
}
