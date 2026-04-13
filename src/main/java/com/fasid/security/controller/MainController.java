package com.fasid.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {

    //must login - browser login form, postman - basic auth

    @GetMapping("/user")  //user, admin
    public String  user(){
        //access this resources must login
        return "User page";
    }


    @GetMapping("/admin") //admin
    public String admin(){
        return "Admin page";
    }

    //USERNAME + PASSWORD
    @GetMapping("/home") // public
    public String home(){
        //access this resources publical_ly
        return "Home page";
    }


    //CSRF + SESSION_ID + USERNAME + PASSWORD
    @PostMapping("/save")
    public String addPost(){
        return "post request";
    }



}
// browser -> MVC - form login
// postman -> rest api calling -> every request username and password must give
// api calling - front end
// api process - back end