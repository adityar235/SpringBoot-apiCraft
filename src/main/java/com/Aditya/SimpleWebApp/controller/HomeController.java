package com.Aditya.SimpleWebApp.controller;

//import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@Controller
public class HomeController {

    @RequestMapping("/")
//    @ResponseBody
    public String greet(){
        return "This is our first Home page of java !";   // without ResController it will return file or page not data
        // Method 1 if we use RestController then it will return data instead of file
        // Method 2 leave the controller and add @ResponseBody below @RequestMapping
    }

    @RequestMapping("/about")
    public String aboutPage()
    {
        return "This is about page !";
    }
}
