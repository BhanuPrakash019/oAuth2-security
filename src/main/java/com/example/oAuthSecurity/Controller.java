package com.example.oAuthSecurity;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/")
    public String bhanu(){
        return "hello from oAuth";
    }
}
