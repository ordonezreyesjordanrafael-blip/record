
package com.mycompany.record;

import com.mycompany.record.record.Person;
import com.mycompany.record.record.Product;

public class Record {

    public static void main(String[] args) {
        /*Person person= new Person("Pedro Aguilar ", 25);
        System.out.println("data one: "+person.name());
        System.out.println("age: "+person.age());*/
        
        Product product = new Product("Maiz",-20);
        product.displayInfo();
    }
}
