package com.example.revision;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Revision {
    @GetMapping("/")
    public String hello(){
        return "This is First Line";
    }

    @GetMapping("/me")
    public String me(){
        return "This side Prasun Mittal.";
    }


}
