
package com.mycompany.record.record;

public record Product (String name, double price){
    public Product {
        if (price<0){
            System.out.println("No se puede ingresar valores negativo. ");
        }
    }
    
    public String displayInfo(){
        
        return "name: "+name+"age: "+ price ;
    }
}
