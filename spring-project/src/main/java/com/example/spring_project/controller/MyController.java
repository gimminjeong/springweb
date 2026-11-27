package com.example.spring_project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MyController {

    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "컨트롤러 정상 작동!";
    }

    @GetMapping("/")
    public String main() {
        System.out.println("메인 컨트롤러 실행!");
        return "main";
    }
}