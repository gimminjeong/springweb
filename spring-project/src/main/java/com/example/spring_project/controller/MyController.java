package com.example.spring_project.controller;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import jakarta.servlet.http.HttpSession;

import com.example.spring_project.controller.classes.newRecord;

//실행 하는지 테스트 할 수 있는 페이지만 추가해둔다.
@Controller
public class MyController {

    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "컨트롤러 정상 작동!";
    }
    
    
    @GetMapping("/")
    @ResponseBody
    public String main() {
        System.out.println("메인 컨트롤러 실행!");
        return "가계부페이지";
    }
    
    
}