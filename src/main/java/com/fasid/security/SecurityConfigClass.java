package com.fasid.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

//predefine objecta customize panna poran
@Configuration
//@EnableWebSecurity //no need it is  optional, if below code is not work give this annotation
public class SecurityConfigClass {

    //bean create - i create object for predefined class

    //csrf - post,put ,delete
    //want to  disable csrf filter

    //one of the filtera disable panna poran
    @Bean
    public SecurityFilterChain  filterChain(HttpSecurity http){
        //use builder pattern
        //it provide a method to customize the filter
        http.csrf(csrf -> csrf.disable()); //csrf filter also not work

        http.authorizeHttpRequests(request -> request.requestMatchers("/user","/admin").authenticated().requestMatchers("/home").permitAll());
        //anonymous, permitAll - both cn use for public api

        //public pages no need user and pass call public api with no auth

        http.formLogin(Customizer.withDefaults()); //means default login page generate panna solran - for browser
        http.httpBasic(Customizer.withDefaults()); //postman can also use
        return http.build(); //all security filter disable but csrf work, we have to disable separately like above
    }

}
