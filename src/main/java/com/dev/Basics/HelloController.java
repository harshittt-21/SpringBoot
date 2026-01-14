package com.dev.Basics;

import com.dev.Basics.app.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {
    @GetMapping("/hey")
    public String hello(){
        return "hey";
    }

    //@GetMapping("/user")
    @RequestMapping(value="/user",method = {RequestMethod.GET,RequestMethod.POST} )
    public User getUser(){
        return new User(2,"hannah","hn@gmail.com");
    }
}
