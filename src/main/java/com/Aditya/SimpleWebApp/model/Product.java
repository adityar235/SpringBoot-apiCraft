package com.Aditya.SimpleWebApp.model;

//import lombok.AllArgsConstructor;
//import lombok.Data;
//import org.springframework.stereotype.Component;

import org.springframework.stereotype.Component;

//@Component///
//@Data
//@AllArgsConstructor  // Constructor to accept the request feature of lombok if this does not work then we need to create a constructor for it manually
//@Component   // not needed as we are not making anhy project of this
public class Product {

    private int prodId;
    private String prodName;
    private int price;

    //🔹 6. Why Default Constructor is Also Needed
    //Spring sometimes creates object first then sets values later using setters.
    public Product(){

    }

    public Product( int prodId, String prodName, int price) {
        this.price = price;
        this.prodId = prodId;
        this.prodName = prodName;
    }

    //⭐ A. Accessing Values (Reading Data)
    //Spring, controllers, UI, JSON responses, etc., need getters
    // Thats why we need to define getter here for every element ok
    // constructor is working but getter has different work to give access to the element
    // When returning data from controller: Spring converts Product object → JSON
    //If getters are missing → JSON conversion fails.
    public int getProdId() {
        return prodId;
    }

    public void setProdId(int prodId) {
        this.prodId = prodId;
    }

    public String getProdName() {
        return prodName;
    }

    public void setProdName(String prodName) {
        this.prodName = prodName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
