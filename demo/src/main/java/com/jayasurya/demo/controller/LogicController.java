package com.jayasurya.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogicController {
    @RequestMapping("/login")
    public String login(){
        return "From Login Controller";
    }
}
