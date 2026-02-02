package com.Aditya.SimpleWebApp.controller;

import com.Aditya.SimpleWebApp.model.Product;
import com.Aditya.SimpleWebApp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService service;

    //@RequestMapping  by default it is get mapping
    @GetMapping("/products")
    public List<Product> getProducts(){
        return service.getProducts();
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable int id){

        return service.getProductById(id);
    }

   @PostMapping("/products")
    public String addProducts(@RequestBody Product prod)
    {
        boolean check = service.addElement(prod);
        if(check)
            return "The product has been added";
        else return "Product failed to add";

    }

    @PutMapping("/products")
    public String updateProduct(@RequestBody Product prod){
        boolean check = service.updateProduct(prod);
        if(check)
            return "Product updated successfully";
        else return "Product not found";
    }

    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable int id)
    {
        boolean check = service.deleteProduct(id);
        if(check)
            return "Product deleted successfully !";
        else return "No product with given id is there";
    }
}
