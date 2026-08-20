package com.example.testdemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @author Moses
 * @date 2026/8/20
 * @description
 */
@Controller
public class UserController {
    @RequestMapping("/login")
    public void Login(){
        System.out.println("hi");
    }
}
