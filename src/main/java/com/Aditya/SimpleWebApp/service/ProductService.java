package com.Aditya.SimpleWebApp.service;

import com.Aditya.SimpleWebApp.model.Product;
import org.springframework.stereotype.Component;
//import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//@Service   // both Service and Component are similar
@Component
public class ProductService{

    // ❌ Problem With Arrays.asList()
    //Arrays.asList() creates:
    //👉 Fixed-size list
    //👉 You can update values
    //👉 But you CANNOT add/remove elements

    // ArrayList → dynamic list → supports add/remove
    // creating dummy data
    List<Product> products = new ArrayList<>(Arrays.asList(
            new Product(101, "Apple", 60000),
            new Product(105, "RealMe", 18000),
            new Product(109, "Samsung", 24000)));

    // Method to return the list of products
    public List<Product> getProducts(){
        return products;
    }

    // method 1 using steam api
    public Product getProductById(int id) {
        return products.stream()
                .filter(p -> p.getProdId() == id)
                .findFirst()
                .orElse(new Product(0, "No Item", 0));
    }
    // method 2 using for loop

    public boolean addElement(Product prod)
    {
        return products.add(prod);
    }

    public boolean updateProduct(Product prod){

        for(Product p : products)
        {
            if(p.getProdId() == prod.getProdId())
            {
                p.setProdName(prod.getProdName());
                p.setPrice(prod.getPrice());
                return true;
            }
        }
        return false;
    }


    public boolean deleteProduct(int id) {

        for(int i=0; i<products.size(); i++)
        {
            if(products.get(i).getProdId() == id)
            {
                products.remove(i);
                return true;
            }
        }
        return false;
    }
}
