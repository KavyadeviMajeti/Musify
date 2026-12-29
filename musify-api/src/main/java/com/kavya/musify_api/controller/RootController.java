package com.kavya.musify_api.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/health")
public class RootController {

    @GetMapping("/check")
    public String checkHealth(){
        return "App is working";
    }


}
