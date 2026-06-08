package com.ayesha.E_com.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController 
{

    @RequestMapping("/")
    public String greeting() {
        return "This endpoint will return all users.";
    }

}
